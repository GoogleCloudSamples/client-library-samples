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
)

func main() {
	projectID := os.Getenv("GOOGLE_CLOUD_PROJECT")
	if projectID == "" {
		log.Fatal("GOOGLE_CLOUD_PROJECT environment variable is required")
	}

	location := os.Getenv("ALLOYDB_LOCATION")
	if location == "" {
		location = os.Getenv("GOOGLE_CLOUD_REGION")
	}
	if location == "" {
		location = "us-central1"
	}

	clusterID := os.Getenv("ALLOYDB_CLUSTER_ID")
	if clusterID == "" {
		log.Fatal("ALLOYDB_CLUSTER_ID environment variable is required")
	}

	ctx := context.Background()
	w := os.Stdout

	if err := listUsers(ctx, w, projectID, location, clusterID); err != nil {
		log.Fatalf("listUsers failed: %v", err)
	}
}
