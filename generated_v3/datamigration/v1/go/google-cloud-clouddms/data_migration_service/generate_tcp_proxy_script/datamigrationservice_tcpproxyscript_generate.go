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

// [START datamigration_v1_datamigrationservice_generate_tcp_proxy_script]

import (
	"context"
	"fmt"
	"io"

	datamigration "cloud.google.com/go/clouddms/apiv1"
	clouddmspb "cloud.google.com/go/clouddms/apiv1/clouddmspb"
)

// generateTcpProxyScript generates a script to configure a TCP proxy VM for a migration job.
func generateTcpProxyScript(ctx context.Context, w io.Writer, projectID string, locationID string, subnetworkID string, migrationJobID string) error {
	migrationJob := fmt.Sprintf("projects/%s/locations/%s/migrationJobs/%s", projectID, locationID, migrationJobID)
	vmSubnet := fmt.Sprintf("projects/%s/regions/%s/subnetworks/%s", projectID, locationID, subnetworkID)
	vmName := "tcp-proxy-vm"
	vmMachineType := "e2-medium"

	client, err := datamigration.NewDataMigrationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataMigrationClient failed: %w", err)
	}
	defer client.Close()

	req := &clouddmspb.GenerateTcpProxyScriptRequest{
		MigrationJob:  migrationJob,
		VmName:        vmName,
		VmMachineType: vmMachineType,
		VmSubnet:      vmSubnet,
	}

	resp, err := client.GenerateTcpProxyScript(ctx, req)
	if err != nil {
		return fmt.Errorf("GenerateTcpProxyScript failed: %w", err)
	}

	fmt.Fprintf(w, "Generated TCP proxy script:\n%s\n", resp.GetScript())
	return nil
}

// [END datamigration_v1_datamigrationservice_generate_tcp_proxy_script]