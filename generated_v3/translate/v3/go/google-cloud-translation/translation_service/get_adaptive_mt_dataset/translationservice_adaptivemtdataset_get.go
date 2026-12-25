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

// [START translate_v3_translationservice_adaptivemtdataset_get]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	"cloud.google.com/go/translate/apiv3/translatepb"
)

// getAdaptiveMtDataset retrieves an Adaptive MT dataset by its resource name.
func getAdaptiveMtDataset(ctx context.Context, w io.Writer, projectID string, locationID string, adaptiveMtDatasetID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/adaptiveMtDatasets/%s", projectID, locationID, adaptiveMtDatasetID)

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("creating TranslationClient: %w", err)
	}
	defer client.Close()

	req := &translatepb.GetAdaptiveMtDatasetRequest{
		Name: name,
	}

	resp, err := client.GetAdaptiveMtDataset(ctx, req)
	if err != nil {
		return fmt.Errorf("getting Adaptive MT dataset %q in project %q, location %q: %w", adaptiveMtDatasetID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved dataset: %s\n", resp.GetName())

	return nil
}

// [END translate_v3_translationservice_adaptivemtdataset_get]