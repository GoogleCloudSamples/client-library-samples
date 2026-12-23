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

// [START firestore_admin_firestoreadmin_backupschedule_create]

import (
	"context"
	"fmt"
	"io"

	admin "cloud.google.com/go/firestore/apiv1/admin"
	adminpb "cloud.google.com/go/firestore/apiv1/admin/adminpb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
	"google.golang.org/protobuf/types/known/durationpb"
)

// createBackupSchedule creates a backup schedule for a Cloud Firestore database.
func createBackupSchedule(ctx context.Context, w io.Writer, projectID string, databaseID string) error {
	parent := fmt.Sprintf("projects/%s/databases/%s", projectID, databaseID)
	backupSchedule := &adminpb.BackupSchedule{
		Retention: &durationpb.Duration{
			Seconds: 604800, // 7 days
		},
		Recurrence: &adminpb.BackupSchedule_DailyRecurrence{
			DailyRecurrence: &adminpb.DailyRecurrence{},
		},
	}

	client, err := admin.NewFirestoreAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("creating FirestoreAdminClient: %w", err)
	}
	defer client.Close()

	req := &adminpb.CreateBackupScheduleRequest{
		Parent:         parent,
		BackupSchedule: backupSchedule,
	}

	resp, err := client.CreateBackupSchedule(ctx, req)
	if status.Code(err) == codes.AlreadyExists {
		// A backup schedule with the same frequency may already exist.
		// Delete the existing daily schedule and recreate it.
		schedules, listErr := client.ListBackupSchedules(ctx, &adminpb.ListBackupSchedulesRequest{Parent: parent})
		if listErr != nil {
			return fmt.Errorf("listing backup schedules for database %q in project %q: %w", databaseID, projectID, listErr)
		}
		for _, s := range schedules.GetBackupSchedules() {
			if s.GetDailyRecurrence() != nil {
				if delErr := client.DeleteBackupSchedule(ctx, &adminpb.DeleteBackupScheduleRequest{Name: s.GetName()}); delErr != nil {
					return fmt.Errorf("deleting existing backup schedule %q in database %q: %w", s.GetName(), databaseID, delErr)
				}
			}
		}
		resp, err = client.CreateBackupSchedule(ctx, req)
	}
	if err != nil {
		return fmt.Errorf("creating backup schedule for database %q in project %q: %w", databaseID, projectID, err)
	}

	fmt.Fprintf(w, "Created backup schedule: %s\n", resp.GetName())

	return nil
}

// [END firestore_admin_firestoreadmin_backupschedule_create]