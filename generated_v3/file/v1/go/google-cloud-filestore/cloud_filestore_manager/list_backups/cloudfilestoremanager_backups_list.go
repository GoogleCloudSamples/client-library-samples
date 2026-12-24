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

// [START file_v1_cloudfilestoremanager_backups_list]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/filestore/apiv1"
	"cloud.google.com/go/filestore/apiv1/filestorepb"
	"google.golang.org/api/iterator"
)

// listBackups lists Filestore backups in a given project and location.
func listBackups(ctx context.Context, w io.Writer, locationID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := filestore.NewCloudFilestoreManagerClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudFilestoreManagerClient: %w", err)
	}
	defer client.Close()

	req := &filestorepb.ListBackupsRequest{
		Parent: parent,
	}

	it := client.ListBackups(ctx, req)
	for {
		backup, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing backups in location %q for project %q: %w", locationID, projectID, err)
		}
		fmt.Fprintf(w, "- %s\n", backup.GetName())
	}

	return nil
}

// [END file_v1_cloudfilestoremanager_backups_list]