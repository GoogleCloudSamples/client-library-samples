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
	hiveCatalogID := os.Getenv("HIVE_CATALOG_ID")
	if hiveCatalogID == "" && len(os.Args) > 1 {
		hiveCatalogID = os.Args[1]
	}
	hiveCatalogID = strings.Trim(hiveCatalogID, "\"'")
	projectID := os.Getenv("PROJECT_ID")
	if projectID == "" && len(os.Args) > 2 {
		projectID = os.Args[2]
	}
	projectID = strings.Trim(projectID, "\"'")
	locationURI := os.Getenv("LOCATION_URI")
	if locationURI == "" && len(os.Args) > 3 {
		locationURI = os.Args[3]
	}
	locationURI = strings.Trim(locationURI, "\"'")

	if err := createHiveCatalog(ctx, w, hiveCatalogID, projectID, locationURI); err != nil {
		log.Fatalf("createHiveCatalog failed: %v", err)
	}
}
