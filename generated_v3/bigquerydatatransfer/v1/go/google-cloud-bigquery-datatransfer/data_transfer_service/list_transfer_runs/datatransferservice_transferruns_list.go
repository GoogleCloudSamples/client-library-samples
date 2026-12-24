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

// [START bigquerydatatransfer_v1_datatransferservice_transferruns_list]

import (
	"context"
	"fmt"
	"io"

	bigquerydatatransfer "cloud.google.com/go/bigquery/datatransfer/apiv1"
	datatransferpb "cloud.google.com/go/bigquery/datatransfer/apiv1/datatransferpb"
	"google.golang.org/api/iterator"
)

// listTransferRuns retrieves and prints the execution history for a transfer configuration.
func listTransferRuns(ctx context.Context, w io.Writer, projectID string, transferConfigID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/transferConfigs/%s", projectID, locationID, transferConfigID)

	client, err := bigquerydatatransfer.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &datatransferpb.ListTransferRunsRequest{
		Parent: parent,
	}

	it := client.ListTransferRuns(ctx, req)
	count := 0
	for {
		run, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListTransferRuns iteration failed: %w", err)
		}
		count++
		fmt.Fprintf(w, "Run: %s, State: %s\n", run.GetName(), run.GetState())
	}
	if count == 0 {
		fmt.Fprintf(w, "No transfer runs found for %s\n", parent)
	}

	return nil
}

// [END bigquerydatatransfer_v1_datatransferservice_transferruns_list]