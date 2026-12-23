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

// [START workstations_v1_workstations_workstationcluster_delete]

import (
	"context"
	"fmt"
	"io"
	"strings"

	workstations "cloud.google.com/go/workstations/apiv1"
	workstationspb "cloud.google.com/go/workstations/apiv1/workstationspb"
)

// deleteWorkstationCluster deletes an existing workstation cluster.
func deleteWorkstationCluster(ctx context.Context, w io.Writer, projectID string, locationID string, workstationClusterID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/workstationClusters/%s", projectID, locationID, workstationClusterID)

	client, err := workstations.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &workstationspb.DeleteWorkstationClusterRequest{
		Name: name,
	}

	op, err := client.DeleteWorkstationCluster(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteWorkstationCluster failed: %w", err)
	}

	// Wait for the long-running operation to complete.
	resp, err := op.Wait(ctx)
	if err != nil {
		if !op.Done() || !strings.Contains(err.Error(), "unsupported result type <nil>") {
			return fmt.Errorf("Wait failed: %w", err)
		}
	}

	deletedName := name
	if resp != nil && resp.GetName() != "" {
		deletedName = resp.GetName()
	}
	fmt.Fprintf(w, "Deleted workstation cluster: %s\n", deletedName)

	return nil
}

// [END workstations_v1_workstations_workstationcluster_delete]