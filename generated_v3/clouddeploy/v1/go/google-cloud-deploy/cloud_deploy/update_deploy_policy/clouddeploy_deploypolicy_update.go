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

// [START clouddeploy_v1_clouddeploy_deploypolicy_update]
import (
	"context"
	"fmt"
	"io"

	deploy "cloud.google.com/go/deploy/apiv1"
	"cloud.google.com/go/deploy/apiv1/deploypb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateDeployPolicy updates an existing Cloud Deploy policy.
func updateDeployPolicy(ctx context.Context, w io.Writer, projectID string, locationID string, deployPolicyID string) error {
	client, err := deploy.NewCloudDeployClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudDeployClient: %w", err)
	}
	defer client.Close()

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}
	deployPolicy := &deploypb.DeployPolicy{
		Name:        fmt.Sprintf("projects/%s/locations/%s/deployPolicies/%s", projectID, locationID, deployPolicyID),
		Description: "Updated deploy policy description",
	}

	req := &deploypb.UpdateDeployPolicyRequest{
		UpdateMask:   updateMask,
		DeployPolicy: deployPolicy,
	}

	op, err := client.UpdateDeployPolicy(ctx, req)
	if err != nil {
		return fmt.Errorf("updating deploy policy %q in location %q of project %q: %w", deployPolicyID, locationID, projectID, err)
	}

	res, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for deploy policy %q update in location %q of project %q: %w", deployPolicyID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated deploy policy: %s\n", res.GetName())
	return nil
}

// [END clouddeploy_v1_clouddeploy_deploypolicy_update]