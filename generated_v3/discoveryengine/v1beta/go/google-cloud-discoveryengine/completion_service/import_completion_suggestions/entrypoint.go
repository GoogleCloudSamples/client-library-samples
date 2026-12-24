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
	collectionID := os.Getenv("COLLECTION_ID")
	if collectionID == "" && len(os.Args) > 3 {
		collectionID = os.Args[3]
	}
	collectionID = strings.Trim(collectionID, "\"'")
	dataStoreID := os.Getenv("DATA_STORE_ID")
	if dataStoreID == "" && len(os.Args) > 4 {
		dataStoreID = os.Args[4]
	}
	dataStoreID = strings.Trim(dataStoreID, "\"'")
	datasetID := os.Getenv("DATASET_ID")
	if datasetID == "" && len(os.Args) > 5 {
		datasetID = os.Args[5]
	}
	datasetID = strings.Trim(datasetID, "\"'")
	tableID := os.Getenv("TABLE_ID")
	if tableID == "" && len(os.Args) > 6 {
		tableID = os.Args[6]
	}
	tableID = strings.Trim(tableID, "\"'")

	if err := importCompletionSuggestions(ctx, w, projectID, locationID, collectionID, dataStoreID, datasetID, tableID); err != nil {
		log.Fatalf("importCompletionSuggestions failed: %v", err)
	}
}
