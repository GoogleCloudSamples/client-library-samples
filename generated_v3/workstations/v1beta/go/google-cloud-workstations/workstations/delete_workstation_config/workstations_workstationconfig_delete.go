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

// [START workstations_v1beta_workstations_workstationconfig_delete]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/longrunning/autogen/longrunningpb"
	workstations "cloud.google.com/go/workstations/apiv1beta"
	workstationspb "cloud.google.com/go/workstations/apiv1beta/workstationspb"
)

// deleteWorkstationConfig deletes an existing workstation configuration.
func deleteWorkstationConfig(ctx context.Context, w io.Writer, projectID string, locationID string, workstationClusterID string, workstationConfigID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/workstationClusters/%s/workstationConfigs/%s", projectID, locationID, workstationClusterID, workstationConfigID)

	client, err := workstations.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &workstationspb.DeleteWorkstationConfigRequest{
		Name: name,
	}

	op, err := client.DeleteWorkstationConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteWorkstationConfig failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		// Workstations delete LROs can complete with an empty result, causing op.Wait to fail decoding.
		lro, getErr := client.GetOperation(ctx, &longrunningpb.GetOperationRequest{Name: op.Name()})
		if getErr != nil || !lro.GetDone() || lro.GetError() != nil {
			return fmt.Errorf("Wait failed: %w", err)
		}
		fmt.Fprintf(w, "Deleted workstation config: %s\n", name)
		return nil
	}

	fmt.Fprintf(w, "Deleted workstation config: %s\n", resp.GetName())
	return nil
}

// [END workstations_v1beta_workstations_workstationconfig_delete]