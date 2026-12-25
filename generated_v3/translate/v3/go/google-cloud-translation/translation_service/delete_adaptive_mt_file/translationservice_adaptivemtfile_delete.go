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

// [START translate_v3_translationservice_adaptivemtfile_delete]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	translatepb "cloud.google.com/go/translate/apiv3/translatepb"
)

// Use the DeleteAdaptiveMtFile method.
func deleteAdaptiveMtFile(ctx context.Context, w io.Writer, projectID string, locationID string, datasetID string, fileID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/adaptiveMtDatasets/%s/adaptiveMtFiles/%s", projectID, locationID, datasetID, fileID)

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewTranslationClient failed: %w", err)
	}
	defer client.Close()

	req := &translatepb.DeleteAdaptiveMtFileRequest{
		Name: name,
	}

	if err := client.DeleteAdaptiveMtFile(ctx, req); err != nil {
		return fmt.Errorf("DeleteAdaptiveMtFile failed: %w", err)
	}

	fmt.Fprintf(w, "Deleted Adaptive MT file: %s\n", name)
	return nil
}

// [END translate_v3_translationservice_adaptivemtfile_delete]