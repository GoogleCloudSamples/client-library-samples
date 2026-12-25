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

// [START workstations_v1beta_workstations_workstationconfig_create]

import (
	"context"
	"fmt"
	"io"

	workstations "cloud.google.com/go/workstations/apiv1beta"
	workstationspb "cloud.google.com/go/workstations/apiv1beta/workstationspb"
)

// Use the CreateWorkstationConfig method.
func createWorkstationConfig(ctx context.Context, w io.Writer, workstationConfigID string, projectID string, locationID string, workstationClusterID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/workstationClusters/%s", projectID, locationID, workstationClusterID)

	gceInstance := &workstationspb.WorkstationConfig_Host_GceInstance{
		MachineType: "e2-standard-4",
	}
	host := &workstationspb.WorkstationConfig_Host{
		Config: &workstationspb.WorkstationConfig_Host_GceInstance_{
			GceInstance: gceInstance,
		},
	}
	workstationConfig := &workstationspb.WorkstationConfig{
		Host: host,
	}

	client, err := workstations.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &workstationspb.CreateWorkstationConfigRequest{
		Parent:              parent,
		WorkstationConfigId: workstationConfigID,
		WorkstationConfig:   workstationConfig,
	}

	op, err := client.CreateWorkstationConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateWorkstationConfig failed: %w", err)
	}

	// CreateWorkstationConfig is a long-running operation; wait for it to complete.
	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created workstation config: %s\n", resp.GetName())

	return nil
}

// [END workstations_v1beta_workstations_workstationconfig_create]