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

// [START bigquerystorage_v1_bigqueryread_read_rows]

import (
	"context"
	"fmt"
	"io"

	bigquerystorage "cloud.google.com/go/bigquery/storage/apiv1"
	"cloud.google.com/go/bigquery/storage/apiv1/storagepb"
)

// readRows reads rows from an existing BigQuery read session stream.
func readRows(ctx context.Context, w io.Writer, projectID string, locationID string, sessionID string, streamID string) error {
	readStream := fmt.Sprintf("projects/%s/locations/%s/sessions/%s/streams/%s", projectID, locationID, sessionID, streamID)

	client, err := bigquerystorage.NewBigQueryReadClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBigQueryReadClient failed: %w", err)
	}
	defer client.Close()

	req := &storagepb.ReadRowsRequest{
		ReadStream: readStream,
	}

	stream, err := client.ReadRows(ctx, req)
	if err != nil {
		return fmt.Errorf("ReadRows failed: %w", err)
	}

	var totalRows int64
	for {
		resp, err := stream.Recv()
		if err == io.EOF {
			break
		}
		if err != nil {
			return fmt.Errorf("stream.Recv failed: %w", err)
		}
		totalRows += resp.GetRowCount()
	}

	fmt.Fprintf(w, "Read %d rows from stream: %s\n", totalRows, readStream)
	return nil
}

// [END bigquerystorage_v1_bigqueryread_read_rows]