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
	zoneID := os.Getenv("ZONE_ID")
	if zoneID == "" && len(os.Args) > 3 {
		zoneID = os.Args[3]
	}
	zoneID = strings.Trim(zoneID, "\"'")
	entityID := os.Getenv("ENTITY_ID")
	if entityID == "" && len(os.Args) > 4 {
		entityID = os.Args[4]
	}
	entityID = strings.Trim(entityID, "\"'")
	partitionID := os.Getenv("PARTITION_ID")
	if partitionID == "" && len(os.Args) > 5 {
		partitionID = os.Args[5]
	}
	partitionID = strings.Trim(partitionID, "\"'")
	projectID := os.Getenv("PROJECT_ID")
	if projectID == "" && len(os.Args) > 6 {
		projectID = os.Args[6]
	}
	projectID = strings.Trim(projectID, "\"'")

	if err := deletePartition(ctx, w, locationID, lakeID, zoneID, entityID, partitionID, projectID); err != nil {
		log.Fatalf("deletePartition failed: %v", err)
	}
}
