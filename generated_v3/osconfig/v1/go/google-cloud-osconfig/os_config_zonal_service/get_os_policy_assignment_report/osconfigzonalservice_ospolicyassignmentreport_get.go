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

// [START osconfig_v1_osconfigzonalservice_ospolicyassignmentreport_get]

import (
	"context"
	"fmt"
	"io"

	osconfig "cloud.google.com/go/osconfig/apiv1"
	"cloud.google.com/go/osconfig/apiv1/osconfigpb"
)

// getOsPolicyAssignmentReport retrieves the OS policy assignment report for a Compute Engine VM instance.
func getOsPolicyAssignmentReport(ctx context.Context, w io.Writer, projectID string, locationID string, instanceID string, osPolicyAssignmentID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/instances/%s/osPolicyAssignments/%s/report", projectID, locationID, instanceID, osPolicyAssignmentID)

	client, err := osconfig.NewOsConfigZonalClient(ctx)
	if err != nil {
		return fmt.Errorf("NewOsConfigZonalClient failed: %w", err)
	}
	defer client.Close()

	req := &osconfigpb.GetOSPolicyAssignmentReportRequest{
		Name: name,
	}

	resp, err := client.GetOSPolicyAssignmentReport(ctx, req)
	if err != nil {
		return fmt.Errorf("GetOSPolicyAssignmentReport (project=%s, location=%s, instance=%s, assignment=%s): %w", projectID, locationID, instanceID, osPolicyAssignmentID, err)
	}

	fmt.Fprintf(w, "Instance: %s\n", resp.GetInstance())
	fmt.Fprintf(w, "LastRunId: %s\n", resp.GetLastRunId())
	fmt.Fprintf(w, "Name: %s\n", resp.GetName())
	fmt.Fprintf(w, "OsPolicyAssignment: %s\n", resp.GetOsPolicyAssignment())
	if resp.GetUpdateTime() != nil {
		fmt.Fprintf(w, "UpdateTime: %s\n", resp.GetUpdateTime().AsTime())
	}
	return nil
}

// [END osconfig_v1_osconfigzonalservice_ospolicyassignmentreport_get]