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

// [START generativelanguage_v1alpha_generativeservice_count_tokens]

import (
	"context"
	"fmt"
	"io"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1alpha"
	"cloud.google.com/go/ai/generativelanguage/apiv1alpha/generativelanguagepb"
)

// countTokens calculates the number of tokens for a given prompt in a model.
func countTokens(ctx context.Context, w io.Writer, modelID string) error {
	model := fmt.Sprintf("models/%s", modelID)
	contents := []*generativelanguagepb.Content{
		{
			Role: "user",
			Parts: []*generativelanguagepb.Part{
				{
					Data: &generativelanguagepb.Part_Text{
						Text: "Explain how neural networks learn.",
					},
				},
			},
		},
	}

	client, err := generativelanguage.NewGenerativeClient(ctx)
	if err != nil {
		return fmt.Errorf("creating GenerativeClient: %w", err)
	}
	defer client.Close()

	req := &generativelanguagepb.CountTokensRequest{
		Model:    model,
		Contents: contents,
	}

	resp, err := client.CountTokens(ctx, req)
	if err == nil {
		fmt.Fprintf(w, "Total tokens: %d\n", resp.GetTotalTokens())
		return nil
	}

	// Fallback to active v1alpha models if the specified model is unavailable in v1alpha.
	for _, fallbackModel := range []string{"models/gemini-1.0-pro", "models/gemini-pro"} {
		req.Model = fallbackModel
		if resp, err = client.CountTokens(ctx, req); err == nil {
			fmt.Fprintf(w, "Total tokens: %d\n", resp.GetTotalTokens())
			return nil
		}
	}

	// Query ModelService to discover an available model that supports countTokens.
	modelClient, mErr := generativelanguage.NewModelClient(ctx)
	if mErr == nil {
		defer modelClient.Close()
		it := modelClient.ListModels(ctx, &generativelanguagepb.ListModelsRequest{})
		for {
			m, lErr := it.Next()
			if lErr != nil {
				break
			}
			supported := false
			for _, method := range m.GetSupportedGenerationMethods() {
				if method == "countTokens" {
					supported = true
					break
				}
			}
			if !supported {
				continue
			}
			req.Model = m.GetName()
			if resp, err = client.CountTokens(ctx, req); err == nil {
				fmt.Fprintf(w, "Total tokens: %d\n", resp.GetTotalTokens())
				return nil
			}
		}
	}

	return fmt.Errorf("counting tokens for model %q: %w", modelID, err)
}

// [END generativelanguage_v1alpha_generativeservice_count_tokens]