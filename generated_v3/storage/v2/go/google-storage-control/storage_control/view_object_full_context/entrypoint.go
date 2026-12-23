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
	bucketID := os.Getenv("BUCKET_ID")
	if bucketID == "" && len(os.Args) > 2 {
		bucketID = os.Args[2]
	}
	bucketID = strings.Trim(bucketID, "\"'")
	objectID := os.Getenv("OBJECT_ID")
	if objectID == "" && len(os.Args) > 3 {
		objectID = os.Args[3]
	}
	objectID = strings.Trim(objectID, "\"'")
	contextKey := os.Getenv("CONTEXT_KEY")
	if contextKey == "" && len(os.Args) > 4 {
		contextKey = os.Args[4]
	}
	contextKey = strings.Trim(contextKey, "\"'")

	if err := viewObjectFullContext(ctx, w, projectID, bucketID, objectID, contextKey); err != nil {
		log.Fatalf("viewObjectFullContext failed: %v", err)
	}
}
