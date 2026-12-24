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

// [START storageinsights_v1_storageinsights_link_dataset]

import (
	"context"
	"fmt"
	"io"
	"time"

	longrunningpb "cloud.google.com/go/longrunning/autogen/longrunningpb"
	storageinsights "cloud.google.com/go/storageinsights/apiv1"
	storageinsightspb "cloud.google.com/go/storageinsights/apiv1/storageinsightspb"
)

// linkDataset links the specified dataset configuration to BigQuery.
func linkDataset(ctx context.Context, w io.Writer, projectID string, locationID string, datasetConfigID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/datasetConfigs/%s", projectID, locationID, datasetConfigID)

	client, err := storageinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &storageinsightspb.LinkDatasetRequest{
		Name: name,
	}

	op, err := client.LinkDataset(ctx, req)
	if err != nil {
		return fmt.Errorf("LinkDataset failed: %w", err)
	}

	for {
		lro, err := client.GetOperation(ctx, &longrunningpb.GetOperationRequest{Name: op.Name()})
		if err != nil {
			return fmt.Errorf("GetOperation failed: %w", err)
		}
		if lro.GetDone() {
			if opErr := lro.GetError(); opErr != nil {
				return fmt.Errorf("LinkDataset operation failed: %s (code %d)", opErr.GetMessage(), opErr.GetCode())
			}
			break
		}
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(5 * time.Second):
		}
	}

	fmt.Fprintf(w, "Dataset successfully linked: %s\n", name)
	return nil
}

// [END storageinsights_v1_storageinsights_link_dataset]