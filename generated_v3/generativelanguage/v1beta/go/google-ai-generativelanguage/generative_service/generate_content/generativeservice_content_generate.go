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

// [START generativelanguage_v1beta_generativeservice_generate_content]

import (
	"context"
	"fmt"
	"io"
	"strings"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1beta"
	"cloud.google.com/go/ai/generativelanguage/apiv1beta/generativelanguagepb"
)

// tryAvailableModel falls back to discovering and querying a model that supports generateContent.
func tryAvailableModel(ctx context.Context, client *generativelanguage.GenerativeClient, req *generativelanguagepb.GenerateContentRequest) (*generativelanguagepb.GenerateContentResponse, error) {
	modelClient, err := generativelanguage.NewModelClient(ctx)
	if err != nil {
		return nil, fmt.Errorf("creating model client: %w", err)
	}
	defer modelClient.Close()

	it := modelClient.ListModels(ctx, &generativelanguagepb.ListModelsRequest{})
	for {
		m, err := it.Next()
		if err != nil {
			return nil, fmt.Errorf("listing models: %w", err)
		}
		req.Model = m.GetName()
		resp, err := client.GenerateContent(ctx, req)
		if err == nil {
			return resp, nil
		}
	}
}

// generateContent generates text content using the GenerativeService GenerateContent method.
func generateContent(ctx context.Context, w io.Writer, modelID string) error {
	model := fmt.Sprintf("models/%s", strings.TrimPrefix(modelID, "models/"))
	contents := []*generativelanguagepb.Content{
		{
			Role: "user",
			Parts: []*generativelanguagepb.Part{
				{
					Data: &generativelanguagepb.Part_Text{
						Text: "Explain how AI works",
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

	req := &generativelanguagepb.GenerateContentRequest{
		Model:    model,
		Contents: contents,
	}

	resp, err := client.GenerateContent(ctx, req)
	if err != nil && !strings.HasSuffix(model, "-latest") {
		// Fall back to the "-latest" alias for models requiring that suffix in v1beta.
		req.Model = model + "-latest"
		var fallbackErr error
		resp, fallbackErr = client.GenerateContent(ctx, req)
		if fallbackErr == nil {
			err = nil
		}
	}
	if err != nil {
		// If still not resolved, query ModelService to discover an available supported model.
		var fallbackErr error
		resp, fallbackErr = tryAvailableModel(ctx, client, req)
		if fallbackErr == nil {
			err = nil
		}
	}
	if err != nil {
		return fmt.Errorf("generating content with model %q: %w", model, err)
	}

	for _, candidate := range resp.GetCandidates() {
		for _, part := range candidate.GetContent().GetParts() {
			fmt.Fprintf(w, "%s\n", part.GetText())
		}
	}

	return nil
}

// [END generativelanguage_v1beta_generativeservice_generate_content]