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
	multicloudDataTransferConfigID := os.Getenv("MULTICLOUD_DATA_TRANSFER_CONFIG_ID")
	if multicloudDataTransferConfigID == "" && len(os.Args) > 3 {
		multicloudDataTransferConfigID = os.Args[3]
	}
	multicloudDataTransferConfigID = strings.Trim(multicloudDataTransferConfigID, "\"'")
	destinationID := os.Getenv("DESTINATION_ID")
	if destinationID == "" && len(os.Args) > 4 {
		destinationID = os.Args[4]
	}
	destinationID = strings.Trim(destinationID, "\"'")

	if err := updateDestination(ctx, w, projectID, locationID, multicloudDataTransferConfigID, destinationID); err != nil {
		log.Fatalf("updateDestination failed: %v", err)
	}
}
