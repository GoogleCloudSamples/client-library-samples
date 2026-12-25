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

// [START translate_v3_translationservice_adaptivemtfile_get]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	translatepb "cloud.google.com/go/translate/apiv3/translatepb"
)

// getAdaptiveMtFile retrieves metadata for an existing Adaptive MT file.
func getAdaptiveMtFile(ctx context.Context, w io.Writer, projectID string, locationID string, adaptiveMtDatasetID string, adaptiveMtFileID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/adaptiveMtDatasets/%s/adaptiveMtFiles/%s", projectID, locationID, adaptiveMtDatasetID, adaptiveMtFileID)

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewTranslationClient failed: %w", err)
	}
	defer client.Close()

	req := &translatepb.GetAdaptiveMtFileRequest{
		Name: name,
	}

	resp, err := client.GetAdaptiveMtFile(ctx, req)
	if err != nil {
		return fmt.Errorf("GetAdaptiveMtFile failed: %w", err)
	}

	fmt.Fprintf(w, "Adaptive MT file: %s\n", resp.GetName())
	fmt.Fprintf(w, "Display name: %s\n", resp.GetDisplayName())
	fmt.Fprintf(w, "Entry count: %d\n", resp.GetEntryCount())

	return nil
}

// [END translate_v3_translationservice_adaptivemtfile_get]