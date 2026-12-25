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

// [START backupdr_v1_backupdr_backupplanassociation_create]

import (
	"context"
	"fmt"
	"io"

	backupdr "cloud.google.com/go/backupdr/apiv1"
	"cloud.google.com/go/backupdr/apiv1/backupdrpb"
)

// createBackupPlanAssociation creates a backup plan association for a workload resource.
func createBackupPlanAssociation(ctx context.Context, w io.Writer, projectID string, locationID string, backupPlanAssociationID string, backupPlanID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	backupPlanAssociation := &backupdrpb.BackupPlanAssociation{
		BackupPlan:   fmt.Sprintf("projects/%s/locations/%s/backupPlans/%s", projectID, locationID, backupPlanID),
		ResourceType: "compute.googleapis.com/Instance",
		Resource:     fmt.Sprintf("projects/%s/zones/us-central1-a/instances/example-instance", projectID),
	}

	client, err := backupdr.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &backupdrpb.CreateBackupPlanAssociationRequest{
		Parent:                  parent,
		BackupPlanAssociationId: backupPlanAssociationID,
		BackupPlanAssociation:   backupPlanAssociation,
	}

	op, err := client.CreateBackupPlanAssociation(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateBackupPlanAssociation failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("operation wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created backup plan association: %s\n", resp.GetName())
	return nil
}

// [END backupdr_v1_backupdr_backupplanassociation_create]