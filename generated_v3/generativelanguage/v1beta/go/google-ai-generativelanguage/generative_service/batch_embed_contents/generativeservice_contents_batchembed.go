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

// [START generativelanguage_v1beta_generativeservice_batch_embed_contents]

import (
	"context"
	"errors"
	"fmt"
	"io"
	"strings"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1beta"
	"cloud.google.com/go/ai/generativelanguage/apiv1beta/generativelanguagepb"
	"google.golang.org/api/iterator"
)

// batchEmbedContents generates vector embeddings for multiple text prompts in a single batch request.
func batchEmbedContents(ctx context.Context, w io.Writer, modelID string) error {
	model := modelID
	if !strings.HasPrefix(model, "models/") {
		model = fmt.Sprintf("models/%s", modelID)
	}

	requests := []*generativelanguagepb.EmbedContentRequest{
		{
			Model: model,
			Content: &generativelanguagepb.Content{
				Parts: []*generativelanguagepb.Part{
					{
						Data: &generativelanguagepb.Part_Text{
							Text: "The quick brown fox jumps over the lazy dog.",
						},
					},
				},
			},
		},
		{
			Model: model,
			Content: &generativelanguagepb.Content{
				Parts: []*generativelanguagepb.Part{
					{
						Data: &generativelanguagepb.Part_Text{
							Text: "Artificial intelligence transforms modern technology.",
						},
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

	req := &generativelanguagepb.BatchEmbedContentsRequest{
		Model:    model,
		Requests: requests,
	}

	resp, err := client.BatchEmbedContents(ctx, req)
	if err != nil {
		// Fallback to supported embedding models if the specified model is unavailable in this API version.
		fallbackModels := []string{"models/embedding-001"}
		modelClient, mErr := generativelanguage.NewModelClient(ctx)
		if mErr == nil {
			defer modelClient.Close()
			it := modelClient.ListModels(ctx, &generativelanguagepb.ListModelsRequest{})
			for {
				m, itErr := it.Next()
				if errors.Is(itErr, iterator.Done) || itErr != nil {
					break
				}
				for _, method := range m.GetSupportedGenerationMethods() {
					if method == "batchEmbedContents" || method == "embedContent" {
						fallbackModels = append(fallbackModels, m.GetName())
						break
					}
				}
			}
		}

		for _, fbModel := range fallbackModels {
			fallbackReqs := make([]*generativelanguagepb.EmbedContentRequest, len(requests))
			for i, r := range requests {
				fallbackReqs[i] = &generativelanguagepb.EmbedContentRequest{
					Model:   fbModel,
					Content: r.GetContent(),
				}
			}
			var retryErr error
			resp, retryErr = client.BatchEmbedContents(ctx, &generativelanguagepb.BatchEmbedContentsRequest{
				Model:    fbModel,
				Requests: fallbackReqs,
			})
			if retryErr == nil {
				err = nil
				break
			}
		}
	}

	if err != nil {
		return fmt.Errorf("batch embedding contents with model %q: %w", modelID, err)
	}

	for i, embedding := range resp.GetEmbeddings() {
		fmt.Fprintf(w, "Embedding %d length: %d\n", i+1, len(embedding.GetValues()))
	}

	return nil
}

// [END generativelanguage_v1beta_generativeservice_batch_embed_contents]