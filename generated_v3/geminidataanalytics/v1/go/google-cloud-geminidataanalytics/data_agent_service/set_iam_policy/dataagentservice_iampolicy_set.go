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

// [START geminidataanalytics_v1_dataagentservice_set_iam_policy]

import (
	"context"
	"fmt"
	"io"

	geminidataanalytics "cloud.google.com/go/geminidataanalytics/apiv1beta"
	"cloud.google.com/go/iam/apiv1/iampb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// Use the SetIamPolicy method.
func setIamPolicy(ctx context.Context, w io.Writer, projectID string, locationID string, dataAgentID string) error {
	resource := fmt.Sprintf("projects/%s/locations/%s/dataAgents/%s", projectID, locationID, dataAgentID)
	policy := &iampb.Policy{
		Bindings: []*iampb.Binding{
			{
				Role: "roles/viewer",
				Members: []string{
					fmt.Sprintf("serviceAccount:%s@appspot.gserviceaccount.com", projectID),
				},
			},
		},
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"bindings"},
	}

	client, err := geminidataanalytics.NewDataAgentClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataAgentClient failed: %w", err)
	}
	defer client.Close()

	req := &iampb.SetIamPolicyRequest{
		Resource:   resource,
		Policy:     policy,
		UpdateMask: updateMask,
	}

	resp, err := client.SetIamPolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("SetIamPolicy failed: %w", err)
	}

	fmt.Fprintf(w, "Successfully set IAM policy for %s (version: %d)\n", resource, resp.GetVersion())
	return nil
}

// [END geminidataanalytics_v1_dataagentservice_set_iam_policy]
