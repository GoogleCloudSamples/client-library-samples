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

// [START dataform_v1beta1_dataform_query_folder_contents]

import (
	"context"
	"fmt"
	"io"
	"time"

	dataform "cloud.google.com/go/dataform/apiv1beta1"
	dataformpb "cloud.google.com/go/dataform/apiv1beta1/dataformpb"
	"google.golang.org/api/iterator"
)

// queryFolderContents queries the contents of a Dataform folder.
func queryFolderContents(ctx context.Context, w io.Writer, projectID string, locationID string, folderID string) error {
	folder := fmt.Sprintf("projects/%s/locations/%s/folders/%s", projectID, locationID, folderID)

	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &dataformpb.QueryFolderContentsRequest{
		Folder: folder,
	}

	count := 0
	it := client.QueryFolderContents(ctx, req)
	for {
		entry, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("QueryFolderContents: %w", err)
		}
		count++
		if f := entry.GetFolder(); f != nil {
			createTime := ""
			if f.GetCreateTime() != nil {
				createTime = f.GetCreateTime().AsTime().Format(time.RFC3339)
			}
			fmt.Fprintf(w, "Folder: CreateTime=%s, DisplayName=%s, Name=%s\n", createTime, f.GetDisplayName(), f.GetName())
		} else if r := entry.GetRepository(); r != nil {
			createTime := ""
			if r.GetCreateTime() != nil {
				createTime = r.GetCreateTime().AsTime().Format(time.RFC3339)
			}
			fmt.Fprintf(w, "Repository: CreateTime=%s, DisplayName=%s, Name=%s\n", createTime, r.GetDisplayName(), r.GetName())
		} else {
			fmt.Fprintf(w, "Folder content entry: %v\n", entry)
		}
	}
	fmt.Fprintf(w, "Total folder entries: %d\n", count)

	return nil
}

// [END dataform_v1beta1_dataform_query_folder_contents]