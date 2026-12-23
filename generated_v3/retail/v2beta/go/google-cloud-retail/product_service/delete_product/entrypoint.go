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
	productID := os.Getenv("PRODUCT_ID")
	if productID == "" && len(os.Args) > 1 {
		productID = os.Args[1]
	}
	productID = strings.Trim(productID, "\"'")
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
	catalogID := os.Getenv("CATALOG_ID")
	if catalogID == "" && len(os.Args) > 4 {
		catalogID = os.Args[4]
	}
	catalogID = strings.Trim(catalogID, "\"'")
	branchID := os.Getenv("BRANCH_ID")
	if branchID == "" && len(os.Args) > 5 {
		branchID = os.Args[5]
	}
	branchID = strings.Trim(branchID, "\"'")

	if err := deleteProduct(ctx, w, productID, projectID, locationID, catalogID, branchID); err != nil {
		log.Fatalf("deleteProduct failed: %v", err)
	}
}
