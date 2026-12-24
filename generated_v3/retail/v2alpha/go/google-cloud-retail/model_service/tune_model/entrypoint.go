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
	catalogID := os.Getenv("CATALOG_ID")
	if catalogID == "" && len(os.Args) > 2 {
		catalogID = os.Args[2]
	}
	catalogID = strings.Trim(catalogID, "\"'")
	modelID := os.Getenv("MODEL_ID")
	if modelID == "" && len(os.Args) > 3 {
		modelID = os.Args[3]
	}
	modelID = strings.Trim(modelID, "\"'")
	projectNumber := os.Getenv("PROJECT_NUMBER")
	if projectNumber == "" && len(os.Args) > 4 {
		projectNumber = os.Args[4]
	}
	projectNumber = strings.Trim(projectNumber, "\"'")

	if err := tuneModel(ctx, w, locationID, catalogID, modelID, projectNumber); err != nil {
		log.Fatalf("tuneModel failed: %v", err)
	}
}
