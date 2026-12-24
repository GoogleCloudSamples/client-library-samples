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
	"fmt"
	"io"
	"log"
	"os"
	"strings"

	analyticshub "cloud.google.com/go/bigquery/dataexchange/apiv1beta1"
	iampb "cloud.google.com/go/iam/apiv1/iampb"
)

func testIamPermissions(ctx context.Context, w io.Writer, projectID string, locationID string, dataExchangeID string) error {
	resource := fmt.Sprintf("projects/%s/locations/%s/dataExchanges/%s", projectID, locationID, dataExchangeID)
	permissions := "analyticshub.dataExchanges.get"

	client, err := analyticshub.NewAnalyticsHubClient(ctx)
	if err != nil {
		return fmt.Errorf("analyticshub.NewAnalyticsHubClient: %w", err)
	}
	defer client.Close()

	req := &iampb.TestIamPermissionsRequest{
		Resource:    resource,
		Permissions: []string{permissions},
	}

	resp, err := client.TestIamPermissions(ctx, req)
	if err != nil {
		return fmt.Errorf("client.TestIamPermissions: %w", err)
	}

	fmt.Fprintf(w, "Allowed permissions: %v\n", resp.GetPermissions())
	return nil
}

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
	dataExchangeID := os.Getenv("DATA_EXCHANGE_ID")
	if dataExchangeID == "" && len(os.Args) > 3 {
		dataExchangeID = os.Args[3]
	}
	dataExchangeID = strings.Trim(dataExchangeID, "\"'")

	if err := testIamPermissions(ctx, w, projectID, locationID, dataExchangeID); err != nil {
		log.Fatalf("testIamPermissions failed: %v", err)
	}
}
