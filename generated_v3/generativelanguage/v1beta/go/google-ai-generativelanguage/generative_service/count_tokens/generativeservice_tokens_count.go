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

// [START generativelanguage_v1beta_generativeservice_count_tokens]

import (
	"context"
	"fmt"
	"io"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1beta"
	"cloud.google.com/go/ai/generativelanguage/apiv1beta/generativelanguagepb"
)

// countTokens counts the input tokens for a specified model and prompt.
func countTokens(ctx context.Context, w io.Writer, modelID string) error {
	model := fmt.Sprintf("models/%s", modelID)
	contents := []*generativelanguagepb.Content{
		{
			Role: "user",
			Parts: []*generativelanguagepb.Part{
				{
					Data: &generativelanguagepb.Part_Text{
						Text: "The quick brown fox jumps over the lazy dog.",
					},
				},
			},
		},
	}

	client, err := generativelanguage.NewGenerativeClient(ctx)
	if err != nil {
		return fmt.Errorf("creating generative client: %w", err)
	}
	defer client.Close()

	req := &generativelanguagepb.CountTokensRequest{
		Model:    model,
		Contents: contents,
	}

	resp, err := client.CountTokens(ctx, req)
	if err != nil {
		return fmt.Errorf("counting tokens for model %q: %w", model, err)
	}

	fmt.Fprintf(w, "Total tokens: %d\n", resp.GetTotalTokens())
	return nil
}

// [END generativelanguage_v1beta_generativeservice_count_tokens]