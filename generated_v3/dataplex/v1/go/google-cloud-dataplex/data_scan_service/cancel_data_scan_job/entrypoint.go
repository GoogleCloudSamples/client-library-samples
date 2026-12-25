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
	locationID := os.Getenv("LOCATION_ID")
	if locationID == "" && len(os.Args) > 1 {
		locationID = os.Args[1]
	}
	locationID = strings.Trim(locationID, "\"'")
	dataScanID := os.Getenv("DATA_SCAN_ID")
	if dataScanID == "" && len(os.Args) > 2 {
		dataScanID = os.Args[2]
	}
	dataScanID = strings.Trim(dataScanID, "\"'")
	dataScanJobID := os.Getenv("DATA_SCAN_JOB_ID")
	if dataScanJobID == "" && len(os.Args) > 3 {
		dataScanJobID = os.Args[3]
	}
	dataScanJobID = strings.Trim(dataScanJobID, "\"'")
	projectID := os.Getenv("PROJECT_ID")
	if projectID == "" && len(os.Args) > 4 {
		projectID = os.Args[4]
	}
	projectID = strings.Trim(projectID, "\"'")

	if err := cancelDataScanJob(ctx, w, locationID, dataScanID, dataScanJobID, projectID); err != nil {
		log.Fatalf("cancelDataScanJob failed: %v", err)
	}
}
