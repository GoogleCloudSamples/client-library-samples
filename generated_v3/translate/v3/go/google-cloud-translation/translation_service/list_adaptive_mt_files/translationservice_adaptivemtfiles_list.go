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

// [START translate_v3_translationservice_adaptivemtfiles_list]

import (
	"context"
	"fmt"
	"io"

	translate "cloud.google.com/go/translate/apiv3"
	translatepb "cloud.google.com/go/translate/apiv3/translatepb"
	"google.golang.org/api/iterator"
)

// listAdaptiveMtFiles lists the files in an Adaptive MT dataset.
func listAdaptiveMtFiles(ctx context.Context, w io.Writer, projectID string, locationID string, adaptiveMtDatasetID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/adaptiveMtDatasets/%s", projectID, locationID, adaptiveMtDatasetID)

	client, err := translate.NewTranslationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewTranslationClient: %w", err)
	}
	defer client.Close()

	req := &translatepb.ListAdaptiveMtFilesRequest{
		Parent: parent,
	}

	it := client.ListAdaptiveMtFiles(ctx, req)
	for {
		file, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("Next: %w", err)
		}
		fmt.Fprintf(w, "File name: %s, Display name: %s, Entry count: %d\n", file.GetName(), file.GetDisplayName(), file.GetEntryCount())
	}

	return nil
}

// [END translate_v3_translationservice_adaptivemtfiles_list]