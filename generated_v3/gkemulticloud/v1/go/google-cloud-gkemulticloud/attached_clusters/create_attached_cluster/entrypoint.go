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
	projectNumber := os.Getenv("PROJECT_NUMBER")
	if projectNumber == "" && len(os.Args) > 4 {
		projectNumber = os.Args[4]
	}
	projectNumber = strings.Trim(projectNumber, "\"'")
	locationID := os.Getenv("LOCATION_ID")
	if locationID == "" && len(os.Args) > 2 {
		locationID = os.Args[2]
	}
	locationID = strings.Trim(locationID, "\"'")
	attachedClusterID := os.Getenv("ATTACHED_CLUSTER_ID")
	if attachedClusterID == "" && len(os.Args) > 3 {
		attachedClusterID = os.Args[3]
	}
	attachedClusterID = strings.Trim(attachedClusterID, "\"'")

	if err := createAttachedCluster(ctx, w, projectID, projectNumber, locationID, attachedClusterID); err != nil {
		log.Fatalf("createAttachedCluster failed: %v", err)
	}
}
