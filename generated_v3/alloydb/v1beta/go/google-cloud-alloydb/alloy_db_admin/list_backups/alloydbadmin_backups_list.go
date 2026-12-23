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

// [START alloydb_v1beta_alloydbadmin_backups_list]

import (
	"context"
	"fmt"
	"io"

	alloydb "cloud.google.com/go/alloydb/apiv1beta"
	alloydbpb "cloud.google.com/go/alloydb/apiv1beta/alloydbpb"
	"google.golang.org/api/iterator"
)

// listBackups retrieves and prints backups in the specified project and location.
func listBackups(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := alloydb.NewAlloyDBAdminClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAlloyDBAdminClient: %w", err)
	}
	defer client.Close()

	req := &alloydbpb.ListBackupsRequest{
		Parent: parent,
	}

	it := client.ListBackups(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListBackups iteration: %w", err)
		}

		fmt.Fprintf(w, "Backup: %s (State: %s)\n", resp.GetName(), resp.GetState())
	}

	return nil
}

// [END alloydb_v1beta_alloydbadmin_backups_list]