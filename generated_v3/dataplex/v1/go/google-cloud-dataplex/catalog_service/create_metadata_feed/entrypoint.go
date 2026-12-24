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
	metadataFeedID := os.Getenv("METADATA_FEED_ID")
	if metadataFeedID == "" && len(os.Args) > 2 {
		metadataFeedID = os.Args[2]
	}
	metadataFeedID = strings.Trim(metadataFeedID, "\"'")
	topicID := os.Getenv("TOPIC_ID")
	if topicID == "" && len(os.Args) > 3 {
		topicID = os.Args[3]
	}
	topicID = strings.Trim(topicID, "\"'")
	projectID := os.Getenv("PROJECT_ID")
	if projectID == "" && len(os.Args) > 4 {
		projectID = os.Args[4]
	}
	projectID = strings.Trim(projectID, "\"'")

	if err := createMetadataFeed(ctx, w, locationID, metadataFeedID, topicID, projectID); err != nil {
		log.Fatalf("createMetadataFeed failed: %v", err)
	}
}
