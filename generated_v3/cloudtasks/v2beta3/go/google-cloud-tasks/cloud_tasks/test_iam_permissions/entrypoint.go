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

	cloudtasks "cloud.google.com/go/cloudtasks/apiv2beta3"
	iampb "cloud.google.com/go/iam/apiv1/iampb"
)

func testIamPermissions(ctx context.Context, w io.Writer, projectID, locationID, queueID string) error {
	client, err := cloudtasks.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("cloudtasks.NewClient: %w", err)
	}
	defer client.Close()

	resource := fmt.Sprintf("projects/%s/locations/%s/queues/%s", projectID, locationID, queueID)
	permissions := []string{
		"cloudtasks.queues.get",
		"cloudtasks.queues.update",
	}

	req := &iampb.TestIamPermissionsRequest{
		Resource:    resource,
		Permissions: permissions,
	}

	response, err := client.TestIamPermissions(ctx, req)
	if err != nil {
		return fmt.Errorf("client.TestIamPermissions: %w", err)
	}

	fmt.Fprintf(w, "Allowed permissions: %v\n", response.GetPermissions())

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
	queueID := os.Getenv("QUEUE_ID")
	if queueID == "" && len(os.Args) > 3 {
		queueID = os.Args[3]
	}
	queueID = strings.Trim(queueID, "\"'")

	if err := testIamPermissions(ctx, w, projectID, locationID, queueID); err != nil {
		log.Fatalf("testIamPermissions failed: %v", err)
	}
}
