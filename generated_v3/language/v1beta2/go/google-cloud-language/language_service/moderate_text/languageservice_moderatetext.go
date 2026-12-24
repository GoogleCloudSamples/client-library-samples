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

// [START language_v1beta2_languageservice_moderate_text]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/language/apiv1beta2"
	"cloud.google.com/go/language/apiv1beta2/languagepb"
)

// moderateText analyzes text for harmful or sensitive categories using the ModerateText method.
func moderateText(ctx context.Context, w io.Writer) error {
	document := &languagepb.Document{
		Type: languagepb.Document_PLAIN_TEXT,
		Source: &languagepb.Document_Content{
			Content: "Sample text to be analyzed and moderated.",
		},
	}

	client, err := language.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Client: %w", err)
	}
	defer client.Close()

	req := &languagepb.ModerateTextRequest{
		Document: document,
	}

	resp, err := client.ModerateText(ctx, req)
	if err != nil {
		return fmt.Errorf("moderating text: %w", err)
	}

	for _, category := range resp.GetModerationCategories() {
		fmt.Fprintf(w, "Category: %s, Confidence: %.2f\n", category.GetName(), category.GetConfidence())
	}

	return nil
}

// [END language_v1beta2_languageservice_moderate_text]