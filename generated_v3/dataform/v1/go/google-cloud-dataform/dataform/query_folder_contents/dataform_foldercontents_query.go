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

// [START dataform_v1_dataform_query_folder_contents]

import (
	"context"
	"errors"
	"fmt"
	"io"

	dataform "cloud.google.com/go/dataform/apiv1"
	"cloud.google.com/go/dataform/apiv1/dataformpb"
	"google.golang.org/api/iterator"
)

// queryFolderContents queries the contents of a Dataform folder.
func queryFolderContents(ctx context.Context, w io.Writer, projectID string, locationID string, folderID string) error {
	folder := fmt.Sprintf("projects/%s/locations/%s/folders/%s", projectID, locationID, folderID)

	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client: %w", err)
	}
	defer client.Close()

	req := &dataformpb.QueryFolderContentsRequest{
		Folder: folder,
	}

	it := client.QueryFolderContents(ctx, req)
	count := 0
	for {
		entry, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("querying folder contents for %q in location %q in project %q: %w", folderID, locationID, projectID, err)
		}
		count++
		fmt.Fprintf(w, "Entry: %v\n", entry)
	}

	fmt.Fprintf(w, "Queried folder contents for %s: %d entries found\n", folder, count)
	return nil
}

// [END dataform_v1_dataform_query_folder_contents]