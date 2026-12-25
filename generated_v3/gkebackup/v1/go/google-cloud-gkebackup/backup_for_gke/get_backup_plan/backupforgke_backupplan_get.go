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

// [START gkebackup_v1_backupforgke_backupplan_get]

import (
	"context"
	"fmt"
	"io"

	gkebackup "cloud.google.com/go/gkebackup/apiv1"
	gkebackuppb "cloud.google.com/go/gkebackup/apiv1/gkebackuppb"
)

// getBackupPlan retrieves an existing BackupPlan by its resource name.
func getBackupPlan(ctx context.Context, w io.Writer, projectID string, locationID string, backupPlanID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/backupPlans/%s", projectID, locationID, backupPlanID)

	client, err := gkebackup.NewBackupForGKEClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBackupForGKEClient: %w", err)
	}
	defer client.Close()

	req := &gkebackuppb.GetBackupPlanRequest{
		Name: name,
	}

	backupPlan, err := client.GetBackupPlan(ctx, req)
	if err != nil {
		return fmt.Errorf("GetBackupPlan: %w", err)
	}

	fmt.Fprintf(w, "Retrieved BackupPlan: %s\n", backupPlan.GetName())
	return nil
}

// [END gkebackup_v1_backupforgke_backupplan_get]