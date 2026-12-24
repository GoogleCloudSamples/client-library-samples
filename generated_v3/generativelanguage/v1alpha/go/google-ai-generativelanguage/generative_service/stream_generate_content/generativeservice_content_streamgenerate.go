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

// [START generativelanguage_v1alpha_generativeservice_stream_generate_content]

import (
	"context"
	"errors"
	"fmt"
	"io"
	"strings"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1alpha"
	"cloud.google.com/go/ai/generativelanguage/apiv1alpha/generativelanguagepb"
)

// streamGenerateContent streams generated content from a generative model.
func streamGenerateContent(ctx context.Context, w io.Writer, modelID string) error {
	model := fmt.Sprintf("models/%s", strings.TrimPrefix(modelID, "models/"))

	prompt := "Write a short poem about the ocean."
	var genConfig *generativelanguagepb.GenerationConfig
	if strings.Contains(strings.ToLower(modelID), "tts") || strings.Contains(strings.ToLower(modelID), "audio") {
		// TTS models require clear instructions to read aloud a given transcript rather than generate text.
		prompt = "Read the following text transcript aloud: The ocean waves roll peacefully onto the shore."
		genConfig = &generativelanguagepb.GenerationConfig{
			ResponseModalities: []generativelanguagepb.GenerationConfig_Modality{
				generativelanguagepb.GenerationConfig_AUDIO,
			},
		}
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
		Model:            model,
		Contents:         contents,
		GenerationConfig: genConfig,
	}

	stream, err := client.StreamGenerateContent(ctx, req)
	if err != nil {
		return fmt.Errorf("streaming content for model %q: %w", model, err)
	}

	for {
		resp, err := stream.Recv()
		if errors.Is(err, io.EOF) {
			break
		}
		if err != nil {
			return fmt.Errorf("receiving stream response for model %q: %w", model, err)
		}
		for _, cand := range resp.GetCandidates() {
			for _, part := range cand.GetContent().GetParts() {
				if text := part.GetText(); text != "" {
					fmt.Fprint(w, text)
				}
				if inlineData := part.GetInlineData(); inlineData != nil {
					fmt.Fprintf(w, "Received %d bytes of %s audio\n", len(inlineData.GetData()), inlineData.GetMimeType())
				}
			}
		}
	}

	return nil
}

// [END generativelanguage_v1alpha_generativeservice_stream_generate_content]