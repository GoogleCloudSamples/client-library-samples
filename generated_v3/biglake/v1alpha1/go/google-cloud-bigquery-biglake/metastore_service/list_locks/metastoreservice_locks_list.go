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

// [START biglake_v1alpha1_metastoreservice_locks_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	biglake "cloud.google.com/go/bigquery/biglake/apiv1alpha1"
	biglakepb "cloud.google.com/go/bigquery/biglake/apiv1alpha1/biglakepb"
	"google.golang.org/api/iterator"
)

// listLocks lists the locks for a BigLake database.
func listLocks(ctx context.Context, w io.Writer, locationID string, catalogID string, databaseID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/databases/%s", projectID, locationID, catalogID, databaseID)

	client, err := biglake.NewMetastoreClient(ctx)
	if err != nil {
		return fmt.Errorf("creating MetastoreClient: %w", err)
	}
	defer client.Close()

	req := &biglakepb.ListLocksRequest{
		Parent: parent,
	}

	it := client.ListLocks(ctx, req)
	var count int
	for {
		lock, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing locks for database %q in catalog %q, location %q, project %q: %w", databaseID, catalogID, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Retrieved lock: %s\n", lock.GetName())
		count++
	}

	if count == 0 {
		fmt.Fprintf(w, "No locks found for database %s\n", databaseID)
	}

	return nil
}

// [END biglake_v1alpha1_metastoreservice_locks_list]