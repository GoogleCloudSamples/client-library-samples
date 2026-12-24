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
	triggerID := os.Getenv("TRIGGER_ID")
	if triggerID == "" && len(os.Args) > 1 {
		triggerID = os.Args[1]
	}
	triggerID = strings.Trim(triggerID, "\"'")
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
	destinationServiceID := os.Getenv("DESTINATION_SERVICE_ID")
	if destinationServiceID == "" && len(os.Args) > 4 {
		destinationServiceID = os.Args[4]
	}
	destinationServiceID = strings.Trim(destinationServiceID, "\"'")

	if err := createTrigger(ctx, w, triggerID, projectID, locationID, destinationServiceID); err != nil {
		log.Fatalf("createTrigger failed: %v", err)
	}
}
