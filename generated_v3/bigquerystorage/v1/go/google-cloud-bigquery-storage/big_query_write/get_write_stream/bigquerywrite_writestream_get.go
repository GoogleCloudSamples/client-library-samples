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

// [START bigquerystorage_v1_bigquerywrite_writestream_get]

import (
	"context"
	"fmt"
	"io"

	bigquerystorage "cloud.google.com/go/bigquery/storage/apiv1"
	storagepb "cloud.google.com/go/bigquery/storage/apiv1/storagepb"
)

// getWriteStream retrieves metadata for an existing write stream.
func getWriteStream(ctx context.Context, w io.Writer, projectID string, datasetID string, tableID string, streamID string) error {
	name := fmt.Sprintf("projects/%s/datasets/%s/tables/%s/streams/%s", projectID, datasetID, tableID, streamID)

	client, err := bigquerystorage.NewBigQueryWriteClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBigQueryWriteClient: %w", err)
	}
	defer client.Close()

	req := &storagepb.GetWriteStreamRequest{
		Name: name,
		View: storagepb.WriteStreamView_FULL,
	}

	stream, err := client.GetWriteStream(ctx, req)
	if err != nil {
		return fmt.Errorf("GetWriteStream: %w", err)
	}

	fmt.Fprintf(w, "Retrieved write stream: %s\n", stream.GetName())
	fmt.Fprintf(w, "Stream type: %s\n", stream.GetType())

	return nil
}

// [END bigquerystorage_v1_bigquerywrite_writestream_get]