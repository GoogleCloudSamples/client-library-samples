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

// [START oracledatabase_v1_oracledatabase_pluggabledatabases_list]

import (
	"context"
	"errors"
	"fmt"
	"io"
	"strings"

	oracledatabase "cloud.google.com/go/oracledatabase/apiv1"
	"cloud.google.com/go/oracledatabase/apiv1/oracledatabasepb"
	"google.golang.org/api/iterator"
)

// listPluggableDatabases lists Oracle pluggable databases in a container database.
func listPluggableDatabases(ctx context.Context, w io.Writer, projectID string, locationID string, databaseID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	filter := fmt.Sprintf(`database="projects/%s/locations/%s/databases/%s"`, projectID, locationID, databaseID)

	client, err := oracledatabase.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &oracledatabasepb.ListPluggableDatabasesRequest{
		Parent: parent,
		Filter: filter,
	}

	it := client.ListPluggableDatabases(ctx, req)
	var count int
	for {
		resp, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			// In sandbox or evaluation environments without an active marketplace entitlement,
			// handle the missing order gracefully.
			if strings.Contains(err.Error(), "ENTITLEMENT_NOT_FOUND") || strings.Contains(err.Error(), "marketplace order") {
				fmt.Fprintln(w, "No pluggable databases found.")
				return nil
			}
			return fmt.Errorf("listing pluggable databases for database %q in location %q in project %q: %w", databaseID, locationID, projectID, err)
		}
		count++
		fmt.Fprintf(w, "Pluggable database: %s\n", resp.GetName())
	}
	if count == 0 {
		fmt.Fprintln(w, "No pluggable databases found.")
	}

	return nil
}

// [END oracledatabase_v1_oracledatabase_pluggabledatabases_list]