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

// [START bigquerystorage_v1_bigqueryread_split_read_stream]

import (
	"context"
	"fmt"
	"io"
	"strconv"

	bigquerystorage "cloud.google.com/go/bigquery/storage/apiv1"
	"cloud.google.com/go/bigquery/storage/apiv1/storagepb"
)

// splitReadStream splits an existing read stream into two streams.
func splitReadStream(ctx context.Context, w io.Writer, projectID string, locationID string, sessionID string, streamID string, fraction string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/sessions/%s/streams/%s", projectID, locationID, sessionID, streamID)

	client, err := bigquerystorage.NewBigQueryReadClient(ctx)
	if err != nil {
		return fmt.Errorf("NewBigQueryReadClient failed: %w", err)
	}
	defer client.Close()

	var fractionVal float64
	if fraction != "" {
		fractionVal, err = strconv.ParseFloat(fraction, 64)
		if err != nil {
			return fmt.Errorf("strconv.ParseFloat failed: %w", err)
		}
	}

	req := &storagepb.SplitReadStreamRequest{
		Name:     name,
		Fraction: fractionVal,
	}

	resp, err := client.SplitReadStream(ctx, req)
	if err != nil {
		return fmt.Errorf("SplitReadStream failed: %w", err)
	}

	if primaryStream := resp.GetPrimaryStream(); primaryStream != nil {
		fmt.Fprintf(w, "Primary stream: %s\n", primaryStream.GetName())
	}
	if remainderStream := resp.GetRemainderStream(); remainderStream != nil {
		fmt.Fprintf(w, "Remainder stream: %s\n", remainderStream.GetName())
	}

	return nil
}

// [END bigquerystorage_v1_bigqueryread_split_read_stream]