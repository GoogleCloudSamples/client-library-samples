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
	"strconv"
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
	clusterID := os.Getenv("CLUSTER_ID")
	if clusterID == "" && len(os.Args) > 3 {
		clusterID = os.Args[3]
	}
	clusterID = strings.Trim(clusterID, "\"'")
	nodeGroupID := os.Getenv("NODE_GROUP_ID")
	if nodeGroupID == "" && len(os.Args) > 4 {
		nodeGroupID = os.Args[4]
	}
	nodeGroupID = strings.Trim(nodeGroupID, "\"'")
	sizeStr := os.Getenv("SIZE")
	if sizeStr == "" && len(os.Args) > 5 {
		sizeStr = os.Args[5]
	}
	sizeStr = strings.Trim(sizeStr, "\"'")
	size, err := strconv.Atoi(sizeStr)
	if err != nil {
		log.Fatalf("invalid SIZE %q: %v", sizeStr, err)
	}

	if err := resizeNodeGroup(ctx, w, projectID, locationID, clusterID, nodeGroupID, size); err != nil {
		log.Fatalf("resizeNodeGroup failed: %v", err)
	}
}
