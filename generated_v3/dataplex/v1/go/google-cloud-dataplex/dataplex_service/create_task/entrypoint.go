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
	lakeID := os.Getenv("LAKE_ID")
	if lakeID == "" && len(os.Args) > 2 {
		lakeID = os.Args[2]
	}
	lakeID = strings.Trim(lakeID, "\"'")
	taskID := os.Getenv("TASK_ID")
	if taskID == "" && len(os.Args) > 3 {
		taskID = os.Args[3]
	}
	taskID = strings.Trim(taskID, "\"'")
	projectID := os.Getenv("PROJECT_ID")
	if projectID == "" && len(os.Args) > 4 {
		projectID = os.Args[4]
	}
	projectID = strings.Trim(projectID, "\"'")
	serviceAccount := os.Getenv("SERVICE_ACCOUNT")
	if serviceAccount == "" && len(os.Args) > 5 {
		serviceAccount = os.Args[5]
	}
	serviceAccount = strings.Trim(serviceAccount, "\"'")
	outputLocation := os.Getenv("OUTPUT_LOCATION")
	if outputLocation == "" && len(os.Args) > 6 {
		outputLocation = os.Args[6]
	}
	outputLocation = strings.Trim(outputLocation, "\"'")

	if err := createTask(ctx, w, locationID, lakeID, taskID, projectID, serviceAccount, outputLocation); err != nil {
		log.Fatalf("createTask failed: %v", err)
	}
}
