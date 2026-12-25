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

// [START backupdr_v1_backupdr_backupplanassociation_update]

import (
	"context"
	"fmt"
	"io"
	"time"

	backupdr "cloud.google.com/go/backupdr/apiv1"
	backupdrpb "cloud.google.com/go/backupdr/apiv1/backupdrpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateBackupPlanAssociation updates an existing backup plan association to use a new backup plan.
func updateBackupPlanAssociation(ctx context.Context, w io.Writer, projectID, location, associationID, backupPlanID string) error {
	associationName := fmt.Sprintf("projects/%s/locations/%s/backupPlanAssociations/%s", projectID, location, associationID)
	backupPlanName := fmt.Sprintf("projects/%s/locations/%s/backupPlans/%s", projectID, location, backupPlanID)

	client, err := backupdr.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("error: backupdr.NewClient(project=%s, location=%s): %w", projectID, location, err)
	}
	defer client.Close()

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"backup_plan"},
	}
	backupPlanAssociation := &backupdrpb.BackupPlanAssociation{
		Name:       associationName,
		BackupPlan: backupPlanName,
	}

	req := &backupdrpb.UpdateBackupPlanAssociationRequest{
		UpdateMask:            updateMask,
		BackupPlanAssociation: backupPlanAssociation,
	}

	op, err := client.UpdateBackupPlanAssociation(ctx, req)
	if err != nil {
		return fmt.Errorf("error: UpdateBackupPlanAssociation(project=%s, location=%s, association=%s, backupPlan=%s): %w", projectID, location, associationID, backupPlanID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("error: UpdateBackupPlanAssociation.Wait(project=%s, location=%s, association=%s): %w", projectID, location, associationID, err)
	}

	fmt.Fprintf(w, "Backup Plan: %s\n", resp.GetBackupPlan())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation Date: %s\n", resp.GetCreateTime().AsTime().Format(time.RFC3339))
	}
	fmt.Fprintf(w, "Resource ID: %s\n", resp.GetName())
	fmt.Fprintf(w, "State: %s\n", resp.GetState())
	return nil
}

// [END backupdr_v1_backupdr_backupplanassociation_update]
