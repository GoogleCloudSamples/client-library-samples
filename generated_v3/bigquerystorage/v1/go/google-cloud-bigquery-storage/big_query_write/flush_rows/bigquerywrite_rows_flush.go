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

// [START bigquerystorage_v1_bigquerywrite_flush_rows]

import (
	"context"
	"fmt"
	"io"
	"strconv"

	bigquerystorage "cloud.google.com/go/bigquery/storage/apiv1"
	storagepb "cloud.google.com/go/bigquery/storage/apiv1/storagepb"
	"google.golang.org/protobuf/types/known/wrapperspb"
)

// flushRows flushes rows in a BigQuery write stream up to the specified offset.
func flushRows(ctx context.Context, w io.Writer, projectID string, datasetID string, tableID string, streamID string, offset string) error {
	writeStream := fmt.Sprintf("projects/%s/datasets/%s/tables/%s/streams/%s", projectID, datasetID, tableID, streamID)

	offsetVal, err := strconv.ParseInt(offset, 10, 64)
	if err != nil {
		return fmt.Errorf("strconv.ParseInt: %w", err)
	}

	client, err := bigquerystorage.NewBigQueryWriteClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBigQueryWriteClient failed: %w", err)
	}
	defer client.Close()

	req := &storagepb.FlushRowsRequest{
		WriteStream: writeStream,
		Offset:      wrapperspb.Int64(offsetVal),
	}

	resp, err := client.FlushRows(ctx, req)
	if err != nil {
		return fmt.Errorf("client.FlushRows failed: %w", err)
	}

	fmt.Fprintf(w, "Flushed rows up to offset: %d\n", resp.GetOffset())

	return nil
}

// [END bigquerystorage_v1_bigquerywrite_flush_rows]