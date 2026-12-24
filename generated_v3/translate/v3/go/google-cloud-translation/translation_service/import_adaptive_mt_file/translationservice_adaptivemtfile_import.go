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

// [START translate_v3_translationservice_import_adaptive_mt_file]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	"cloud.google.com/go/translate/apiv3/translatepb"
)

// importAdaptiveMtFile imports translation data into an existing Adaptive MT dataset.
func importAdaptiveMtFile(ctx context.Context, w io.Writer, projectID string, locationID string, datasetID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/adaptiveMtDatasets/%s", projectID, locationID, datasetID)
	fileInputSource := &translatepb.FileInputSource{
		DisplayName: "sample_sentences.tsv",
		MimeType:    "text/tab-separated-values",
		Content:     []byte("Hello world\tBonjour le monde\n"),
	}

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewTranslationClient failed: %w", err)
	}
	defer client.Close()

	req := &translatepb.ImportAdaptiveMtFileRequest{
		Parent: parent,
		Source: &translatepb.ImportAdaptiveMtFileRequest_FileInputSource{
			FileInputSource: fileInputSource,
		},
	}

	resp, err := client.ImportAdaptiveMtFile(ctx, req)
	if err != nil {
		return fmt.Errorf("ImportAdaptiveMtFile failed: %w", err)
	}

	fmt.Fprintf(w, "Imported file: %s (entries: %d)\n", resp.GetAdaptiveMtFile().GetName(), resp.GetAdaptiveMtFile().GetEntryCount())

	return nil
}

// [END translate_v3_translationservice_import_adaptive_mt_file]