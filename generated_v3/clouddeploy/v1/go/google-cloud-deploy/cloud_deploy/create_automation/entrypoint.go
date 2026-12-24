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
	automationID := os.Getenv("AUTOMATION_ID")
	if automationID == "" && len(os.Args) > 2 {
		automationID = os.Args[2]
	}
	automationID = strings.Trim(automationID, "\"'")
	serviceAccount := os.Getenv("SERVICE_ACCOUNT")
	if serviceAccount == "" && len(os.Args) > 3 {
		serviceAccount = os.Args[3]
	}
	serviceAccount = strings.Trim(serviceAccount, "\"'")
	deliveryPipelineID := os.Getenv("DELIVERY_PIPELINE_ID")
	if deliveryPipelineID == "" && len(os.Args) > 4 {
		deliveryPipelineID = os.Args[4]
	}
	deliveryPipelineID = strings.Trim(deliveryPipelineID, "\"'")
	locationID := os.Getenv("LOCATION_ID")
	if locationID == "" && len(os.Args) > 5 {
		locationID = os.Args[5]
	}
	locationID = strings.Trim(locationID, "\"'")

	if err := createAutomation(ctx, w, projectID, automationID, serviceAccount, deliveryPipelineID, locationID); err != nil {
		log.Fatalf("createAutomation failed: %v", err)
	}
}
