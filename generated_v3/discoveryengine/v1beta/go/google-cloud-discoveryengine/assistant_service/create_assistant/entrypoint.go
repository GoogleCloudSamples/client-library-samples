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
	assistantID := os.Getenv("ASSISTANT_ID")
	if assistantID == "" && len(os.Args) > 1 {
		assistantID = os.Args[1]
	}
	assistantID = strings.Trim(assistantID, "\"'")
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
	collectionID := os.Getenv("COLLECTION_ID")
	if collectionID == "" && len(os.Args) > 4 {
		collectionID = os.Args[4]
	}
	collectionID = strings.Trim(collectionID, "\"'")
	engineID := os.Getenv("ENGINE_ID")
	if engineID == "" && len(os.Args) > 5 {
		engineID = os.Args[5]
	}
	engineID = strings.Trim(engineID, "\"'")

	if err := createAssistant(ctx, w, assistantID, projectID, locationID, collectionID, engineID); err != nil {
		log.Fatalf("createAssistant failed: %v", err)
	}
}
