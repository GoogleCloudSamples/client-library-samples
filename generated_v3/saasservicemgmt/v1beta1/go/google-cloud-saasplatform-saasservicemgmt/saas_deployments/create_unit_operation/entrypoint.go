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
	unitOperationID := os.Getenv("UNIT_OPERATION_ID")
	if unitOperationID == "" && len(os.Args) > 1 {
		unitOperationID = os.Args[1]
	}
	unitOperationID = strings.Trim(unitOperationID, "\"'")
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
	unitID := os.Getenv("UNIT_ID")
	if unitID == "" && len(os.Args) > 4 {
		unitID = os.Args[4]
	}
	unitID = strings.Trim(unitID, "\"'")

	if err := createUnitOperation(ctx, w, unitOperationID, projectID, locationID, unitID); err != nil {
		log.Fatalf("createUnitOperation failed: %v", err)
	}
}
