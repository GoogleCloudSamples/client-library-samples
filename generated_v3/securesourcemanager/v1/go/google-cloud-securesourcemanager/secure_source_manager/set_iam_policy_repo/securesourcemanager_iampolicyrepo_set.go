// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START securesourcemanager_v1_securesourcemanager_set_iam_policy_repo]

import (
	"context"
	"fmt"
	"io"

	iampb "cloud.google.com/go/iam/apiv1/iampb"
	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// setIamPolicyRepo sets the IAM policy for a repository in Secure Source Manager.
func setIamPolicyRepo(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string) error {
	resource := fmt.Sprintf("projects/%s/locations/%s/repositories/%s", projectID, locationID, repositoryID)
	policy := &iampb.Policy{
		Bindings: []*iampb.Binding{
			{
				Role: "roles/securesourcemanager.repoReader",
				Members: []string{
					fmt.Sprintf("serviceAccount:%s@appspot.gserviceaccount.com", projectID),
				},
			},
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"bindings"},
	}

	client, err := securesourcemanager.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("securesourcemanager.NewClient: %w", err)
	}
	defer client.Close()

	req := &iampb.SetIamPolicyRequest{
		Resource:   resource,
		Policy:     policy,
		UpdateMask: updateMask,
	}

	response, err := client.SetIamPolicyRepo(ctx, req)
	if err != nil {
		return fmt.Errorf("SetIamPolicyRepo: %w", err)
	}

	fmt.Fprintf(w, "Updated IAM policy for repository: %s\n", resource)
	for _, binding := range response.GetBindings() {
		fmt.Fprintf(w, "Role: %s, Members: %v\n", binding.GetRole(), binding.GetMembers())
	}

	return nil
}

// [END securesourcemanager_v1_securesourcemanager_set_iam_policy_repo]
