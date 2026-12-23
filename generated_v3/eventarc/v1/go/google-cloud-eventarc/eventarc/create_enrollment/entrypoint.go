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
	enrollmentID := os.Getenv("ENROLLMENT_ID")
	if enrollmentID == "" && len(os.Args) > 1 {
		enrollmentID = os.Args[1]
	}
	enrollmentID = strings.Trim(enrollmentID, "\"'")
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
	messageBusID := os.Getenv("MESSAGE_BUS_ID")
	if messageBusID == "" && len(os.Args) > 4 {
		messageBusID = os.Args[4]
	}
	messageBusID = strings.Trim(messageBusID, "\"'")
	pipelineID := os.Getenv("PIPELINE_ID")
	if pipelineID == "" && len(os.Args) > 5 {
		pipelineID = os.Args[5]
	}
	pipelineID = strings.Trim(pipelineID, "\"'")

	if err := createEnrollment(ctx, w, enrollmentID, projectID, locationID, messageBusID, pipelineID); err != nil {
		log.Fatalf("createEnrollment failed: %v", err)
	}
}
