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
	storagePoolID := os.Getenv("STORAGE_POOL_ID")
	if storagePoolID == "" && len(os.Args) > 2 {
		storagePoolID = os.Args[2]
	}
	storagePoolID = strings.Trim(storagePoolID, "\"'")
	ontapResourcePath := os.Getenv("ONTAP_RESOURCE_PATH")
	if ontapResourcePath == "" && len(os.Args) > 3 {
		ontapResourcePath = os.Args[3]
	}
	ontapResourcePath = strings.Trim(ontapResourcePath, "\"'")
	projectID := os.Getenv("PROJECT_ID")
	if projectID == "" && len(os.Args) > 4 {
		projectID = os.Args[4]
	}
	projectID = strings.Trim(projectID, "\"'")

	if err := executeOntapPatch(ctx, w, locationID, storagePoolID, ontapResourcePath, projectID); err != nil {
		log.Fatalf("executeOntapPatch failed: %v", err)
	}
}
