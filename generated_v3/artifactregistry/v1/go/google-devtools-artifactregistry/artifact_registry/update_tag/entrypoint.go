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
	repositoryID := os.Getenv("REPOSITORY_ID")
	if repositoryID == "" && len(os.Args) > 3 {
		repositoryID = os.Args[3]
	}
	repositoryID = strings.Trim(repositoryID, "\"'")
	packageID := os.Getenv("PACKAGE_ID")
	if packageID == "" && len(os.Args) > 4 {
		packageID = os.Args[4]
	}
	packageID = strings.Trim(packageID, "\"'")
	tagID := os.Getenv("TAG_ID")
	if tagID == "" && len(os.Args) > 5 {
		tagID = os.Args[5]
	}
	tagID = strings.Trim(tagID, "\"'")
	versionID := os.Getenv("VERSION_ID")
	if versionID == "" && len(os.Args) > 6 {
		versionID = os.Args[6]
	}
	versionID = strings.Trim(versionID, "\"'")

	if err := updateTag(ctx, w, projectID, locationID, repositoryID, packageID, tagID, versionID); err != nil {
		log.Fatalf("updateTag failed: %v", err)
	}
}
