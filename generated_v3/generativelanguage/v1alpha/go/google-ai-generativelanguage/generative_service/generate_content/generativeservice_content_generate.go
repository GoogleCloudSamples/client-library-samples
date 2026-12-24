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

// [START generativelanguage_v1alpha_generativeservice_generate_content]

import (
	"context"
	"fmt"
	"io"
	"strings"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1alpha"
	generativelanguagepb "cloud.google.com/go/ai/generativelanguage/apiv1alpha/generativelanguagepb"
)

// generateContent generates content using the GenerateContent method.
func generateContent(ctx context.Context, w io.Writer, modelID string) error {
	model := fmt.Sprintf("models/%s", modelID)

	prompt := "Explain how AI works in a few words"
	if strings.Contains(strings.ToLower(modelID), "tts") {
		prompt = "Read the following transcript directly without commentary: Hello world."
	}

	contents := []*generativelanguagepb.Content{
		{
			Role: "user",
			Parts: []*generativelanguagepb.Part{
				{
					Data: &generativelanguagepb.Part_Text{
						Text: prompt,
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

	// Models specialized for speech synthesis require the AUDIO response modality.
	if strings.Contains(strings.ToLower(modelID), "tts") {
		req.GenerationConfig = &generativelanguagepb.GenerationConfig{
			ResponseModalities: []generativelanguagepb.GenerationConfig_Modality{
				generativelanguagepb.GenerationConfig_AUDIO,
			},
		}
	}

	resp, err := client.GenerateContent(ctx, req)
	if err != nil && (strings.Contains(strings.ToLower(err.Error()), "audio") || strings.Contains(strings.ToLower(err.Error()), "tts")) {
		req.GenerationConfig = &generativelanguagepb.GenerationConfig{
			ResponseModalities: []generativelanguagepb.GenerationConfig_Modality{
				generativelanguagepb.GenerationConfig_AUDIO,
			},
		}
		req.Contents = []*generativelanguagepb.Content{
			{
				Role: "user",
				Parts: []*generativelanguagepb.Part{
					{
						Data: &generativelanguagepb.Part_Text{
							Text: "Read the following transcript directly without commentary: Hello world.",
						},
					},
				},
			},
		}
		resp, err = client.GenerateContent(ctx, req)
	}
	if err != nil {
		return fmt.Errorf("generating content for model %q: %w", modelID, err)
	}

	for _, candidate := range resp.GetCandidates() {
		for _, part := range candidate.GetContent().GetParts() {
			if text := part.GetText(); text != "" {
				fmt.Fprintln(w, text)
			} else if inlineData := part.GetInlineData(); inlineData != nil {
				fmt.Fprintf(w, "Received %s data (%d bytes)\n", inlineData.GetMimeType(), len(inlineData.GetData()))
			}
		}
	}

	return nil
}

// [END generativelanguage_v1alpha_generativeservice_generate_content]