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
	databaseID := os.Getenv("DATABASE_ID")
	if databaseID == "" && len(os.Args) > 3 {
		databaseID = os.Args[3]
	}
	databaseID = strings.Trim(databaseID, "\"'")
	tableID := os.Getenv("TABLE_ID")
	if tableID == "" && len(os.Args) > 4 {
		tableID = os.Args[4]
	}
	tableID = strings.Trim(tableID, "\"'")
	newTableID := os.Getenv("NEW_TABLE_ID")
	if newTableID == "" && len(os.Args) > 5 {
		newTableID = os.Args[5]
	}
	newTableID = strings.Trim(newTableID, "\"'")
	projectID := os.Getenv("PROJECT_ID")
	if projectID == "" && len(os.Args) > 6 {
		projectID = os.Args[6]
	}
	projectID = strings.Trim(projectID, "\"'")

	if err := renameTable(ctx, w, locationID, catalogID, databaseID, tableID, newTableID, projectID); err != nil {
		log.Fatalf("renameTable failed: %v", err)
	}
}
