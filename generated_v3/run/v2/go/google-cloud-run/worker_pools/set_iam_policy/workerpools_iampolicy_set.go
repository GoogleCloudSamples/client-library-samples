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

// [START run_v2_workerpools_set_iam_policy]

import (
	"context"
	"fmt"
	"io"

	iampb "cloud.google.com/go/iam/apiv1/iampb"
	run "cloud.google.com/go/run/apiv2"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// setIamPolicy sets the IAM policy on a Cloud Run WorkerPool.
func setIamPolicy(ctx context.Context, w io.Writer, projectID string, projectNumber string, locationID string, workerPoolID string) error {
	resource := fmt.Sprintf("projects/%s/locations/%s/workerPools/%s", projectID, locationID, workerPoolID)

	policy := &iampb.Policy{
		Bindings: []*iampb.Binding{
			{
				Role: "roles/run.viewer",
				Members: []string{
					fmt.Sprintf("serviceAccount:%s-compute@developer.gserviceaccount.com", projectNumber),
				},
			},
		},
	}

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"bindings"},
	}

	client, err := run.NewWorkerPoolsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewWorkerPoolsClient: %w", err)
	}
	defer client.Close()

	req := &iampb.SetIamPolicyRequest{
		Resource:   resource,
		Policy:     policy,
		UpdateMask: updateMask,
	}

	response, err := client.SetIamPolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("SetIamPolicy: %w", err)
	}

	fmt.Fprintf(w, "Updated IAM policy for %s with %d bindings\n", resource, len(response.GetBindings()))
	return nil
}

// [END run_v2_workerpools_set_iam_policy]