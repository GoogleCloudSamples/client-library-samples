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

// [START bigquerystorage_v1beta1_bigquerystorage_readsession_create]

import (
	"context"
	"fmt"
	"io"

	storage "cloud.google.com/go/bigquery/storage/apiv1beta1"
	storagepb "cloud.google.com/go/bigquery/storage/apiv1beta1/storagepb"
)

// createReadSession creates a read session for reading data from a BigQuery table.
func createReadSession(ctx context.Context, w io.Writer, projectID string, datasetID string, tableID string) error {
	tableReference := &storagepb.TableReference{
		ProjectId: projectID,
		DatasetId: datasetID,
		TableId:   tableID,
	}
	parent := fmt.Sprintf("projects/%s", projectID)

	client, err := storage.NewBigQueryStorageClient(ctx)
	if err != nil {
		return fmt.Errorf("creating BigQueryStorageClient: %w", err)
	}
	defer client.Close()

	req := &storagepb.CreateReadSessionRequest{
		Parent:         parent,
		TableReference: tableReference,
	}

	session, err := client.CreateReadSession(ctx, req)
	if err != nil {
		return fmt.Errorf("creating read session for table %q in project %q: %w", tableID, projectID, err)
	}

	fmt.Fprintf(w, "Created read session: %s\n", session.GetName())
	return nil
}

// [END bigquerystorage_v1beta1_bigquerystorage_readsession_create]