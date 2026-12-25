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

// [START workstations_v1_workstations_workstation_delete]

import (
	"context"
	"fmt"
	"io"
	"strings"

	workstations "cloud.google.com/go/workstations/apiv1"
	workstationspb "cloud.google.com/go/workstations/apiv1/workstationspb"
)

// deleteWorkstation deletes an existing workstation.
func deleteWorkstation(ctx context.Context, w io.Writer, projectID string, locationID string, workstationClusterID string, workstationConfigID string, workstationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/workstationClusters/%s/workstationConfigs/%s/workstations/%s",
		projectID, locationID, workstationClusterID, workstationConfigID, workstationID)

	client, err := workstations.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &workstationspb.DeleteWorkstationRequest{
		Name: name,
	}

	op, err := client.DeleteWorkstation(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteWorkstation: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		if !op.Done() || !strings.Contains(err.Error(), "unsupported result type <nil>") {
			return fmt.Errorf("Wait: %w", err)
		}
	}

	deletedName := name
	if resp != nil && resp.GetName() != "" {
		deletedName = resp.GetName()
	}
	fmt.Fprintf(w, "Deleted workstation: %s\n", deletedName)
	return nil
}

// [END workstations_v1_workstations_workstation_delete]