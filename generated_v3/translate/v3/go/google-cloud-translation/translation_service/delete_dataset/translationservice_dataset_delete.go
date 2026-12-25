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

// [START translate_v3_translationservice_dataset_delete]

import (
	"context"
	"fmt"
	"io"
	"time"

	longrunningpb "cloud.google.com/go/longrunning/autogen/longrunningpb"
	translate "cloud.google.com/go/translate/apiv3"
	translatepb "cloud.google.com/go/translate/apiv3/translatepb"
)

// deleteDataset deletes a dataset using Cloud Translation API.
func deleteDataset(ctx context.Context, w io.Writer, projectID string, locationID string, datasetID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/datasets/%s", projectID, locationID, datasetID)

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewTranslationClient: %w", err)
	}
	defer client.Close()

	req := &translatepb.DeleteDatasetRequest{
		Name: name,
	}

	op, err := client.DeleteDataset(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteDataset: %w", err)
	}

	// DeleteDataset is a long-running operation; poll until it completes.
	for {
		lro, err := client.GetOperation(ctx, &longrunningpb.GetOperationRequest{
			Name: op.Name(),
		})
		if err != nil {
			return fmt.Errorf("GetOperation: %w", err)
		}
		if lro.GetDone() {
			if opErr := lro.GetError(); opErr != nil {
				return fmt.Errorf("DeleteDataset operation failed: %s (code %d)", opErr.GetMessage(), opErr.GetCode())
			}
			break
		}
		select {
		case <-ctx.Done():
			return ctx.Err()
		case <-time.After(2 * time.Second):
		}
	}

	fmt.Fprintf(w, "Deleted dataset: %s\n", name)

	return nil
}

// [END translate_v3_translationservice_dataset_delete]
