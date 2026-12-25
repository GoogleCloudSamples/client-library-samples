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

import (
	"context"
	"log"
	"os"
	"strings"
)

func main() {
	ctx := context.Background()
	w := os.Stdout

	// Support environment variables with optional CLI argument overrides
	projectID := os.Getenv("PROJECT_ID")
	if projectID == "" && len(os.Args) > 1 {
		projectID = os.Args[1]
	}
	projectID = strings.Trim(projectID, "\"'")
	locationID := os.Getenv("LOCATION_ID")
	if locationID == "" && len(os.Args) > 2 {
		locationID = os.Args[2]
	}
	locationID = strings.Trim(locationID, "\"'")
	restorePlanID := os.Getenv("RESTORE_PLAN_ID")
	if restorePlanID == "" && len(os.Args) > 3 {
		restorePlanID = os.Args[3]
	}
	restorePlanID = strings.Trim(restorePlanID, "\"'")
	backupPlanID := os.Getenv("BACKUP_PLAN_ID")
	if backupPlanID == "" && len(os.Args) > 4 {
		backupPlanID = os.Args[4]
	}
	backupPlanID = strings.Trim(backupPlanID, "\"'")
	clusterID := os.Getenv("CLUSTER_ID")
	if clusterID == "" && len(os.Args) > 5 {
		clusterID = os.Args[5]
	}
	clusterID = strings.Trim(clusterID, "\"'")

	if err := createRestorePlan(ctx, w, projectID, locationID, restorePlanID, backupPlanID, clusterID); err != nil {
		log.Fatalf("createRestorePlan failed: %v", err)
	}
}
