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

// [START notebooks_v1_managednotebookservice_runtimes_list]

import (
	"context"
	"fmt"
	"io"

	notebooks "cloud.google.com/go/notebooks/apiv1"
	notebookspb "cloud.google.com/go/notebooks/apiv1/notebookspb"
	"google.golang.org/api/iterator"
)

// listRuntimes lists the Managed Notebook runtimes in the specified location.
func listRuntimes(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := notebooks.NewManagedNotebookClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ManagedNotebookClient: %w", err)
	}
	defer client.Close()

	req := &notebookspb.ListRuntimesRequest{
		Parent: parent,
	}

	it := client.ListRuntimes(ctx, req)
	var count int
	for {
		runtime, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing runtimes in project %q, location %q: %w", projectID, locationID, err)
		}
		fmt.Fprintf(w, "Runtime: %s\n", runtime.GetName())
		count++
	}

	if count == 0 {
		fmt.Fprintln(w, "No runtimes found.")
	}

	return nil
}

// [END notebooks_v1_managednotebookservice_runtimes_list]