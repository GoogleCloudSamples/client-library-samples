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
	"strconv"
	"strings"
)

func main() {
	ctx := context.Background()
	w := os.Stdout

	// Support environment variables with optional CLI argument overrides
	clusterID := os.Getenv("CLUSTER_ID")
	if clusterID == "" && len(os.Args) > 1 {
		clusterID = os.Args[1]
	}
	clusterID = strings.Trim(clusterID, "\"'")
	projectID := os.Getenv("PROJECT_ID")
	if projectID == "" && len(os.Args) > 2 {
		projectID = os.Args[2]
	}
	projectID = strings.Trim(projectID, "\"'")
	locationID := os.Getenv("LOCATION_ID")
	if locationID == "" && len(os.Args) > 3 {
		locationID = os.Args[3]
	}
	locationID = strings.Trim(locationID, "\"'")
	networkID := os.Getenv("NETWORK_ID")
	if networkID == "" && len(os.Args) > 4 {
		networkID = os.Args[4]
	}
	networkID = strings.Trim(networkID, "\"'")
	cloudsqlInstanceID := os.Getenv("CLOUDSQL_INSTANCE_ID")
	if cloudsqlInstanceID == "" && len(os.Args) > 5 {
		cloudsqlInstanceID = os.Args[5]
	}
	cloudsqlInstanceID = strings.Trim(cloudsqlInstanceID, "\"'")
	cloudsqlBackupRunIDStr := os.Getenv("CLOUDSQL_BACKUP_RUN_ID")
	if cloudsqlBackupRunIDStr == "" && len(os.Args) > 6 {
		cloudsqlBackupRunIDStr = os.Args[6]
	}
	cloudsqlBackupRunIDStr = strings.Trim(cloudsqlBackupRunIDStr, "\"'")
	cloudsqlBackupRunID, err := strconv.ParseInt(cloudsqlBackupRunIDStr, 10, 64)
	if err != nil {
		log.Fatalf("invalid CLOUDSQL_BACKUP_RUN_ID %q: %v", cloudsqlBackupRunIDStr, err)
	}

	if err := restoreFromCloudSql(ctx, w, clusterID, projectID, locationID, networkID, cloudsqlInstanceID, cloudsqlBackupRunID); err != nil {
		log.Fatalf("restoreFromCloudSql failed: %v", err)
	}
}
