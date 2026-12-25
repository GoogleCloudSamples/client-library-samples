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

// [START auditmanager_v1_auditmanager_auditschedules_list]

import (
	"context"
	"fmt"
	"io"

	auditmanager "cloud.google.com/go/auditmanager/apiv1"
	auditmanagerpb "cloud.google.com/go/auditmanager/apiv1/auditmanagerpb"
	"google.golang.org/api/iterator"
)

// listAuditSchedules retrieves and prints all audit schedules for the specified project and location.
func listAuditSchedules(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := auditmanager.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client for project %q, location %q: %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &auditmanagerpb.ListAuditSchedulesRequest{
		Parent: parent,
	}

	it := client.ListAuditSchedules(ctx, req)
	var count int
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing audit schedules in project %q, location %q: %w", projectID, locationID, err)
		}
		fmt.Fprintf(w, "Audit schedule: %s\n", resp.GetName())
		count++
	}

	if count == 0 {
		fmt.Fprintln(w, "No audit schedules found.")
	}

	return nil
}

// [END auditmanager_v1_auditmanager_auditschedules_list]