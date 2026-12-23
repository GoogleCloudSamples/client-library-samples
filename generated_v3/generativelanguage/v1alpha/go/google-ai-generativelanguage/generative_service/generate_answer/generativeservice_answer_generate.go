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

// [START generativelanguage_v1alpha_generativeservice_generate_answer]

import (
	"context"
	"fmt"
	"io"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1alpha"
	"cloud.google.com/go/ai/generativelanguage/apiv1alpha/generativelanguagepb"
)

// generateAnswer demonstrates generating a grounded answer using inline passages.
func generateAnswer(ctx context.Context, w io.Writer, modelID string) error {
	model := fmt.Sprintf("models/%s", modelID)
	answerStyle := generativelanguagepb.GenerateAnswerRequest_ABSTRACTIVE

	userContent := &generativelanguagepb.Content{
		Role: "user",
		Parts: []*generativelanguagepb.Part{
			{
				Data: &generativelanguagepb.Part_Text{
					Text: "What is the highest mountain on Earth?",
				},
			},
		},
	}
	contents := []*generativelanguagepb.Content{userContent}

	passageContent := &generativelanguagepb.Content{
		Parts: []*generativelanguagepb.Part{
			{
				Data: &generativelanguagepb.Part_Text{
					Text: "Mount Everest is Earth's highest mountain above sea level.",
				},
			},
		},
	}
	inlinePassages := &generativelanguagepb.GroundingPassages{
		Passages: []*generativelanguagepb.GroundingPassage{
			{
				Id:      "passage1",
				Content: passageContent,
			},
		},
	}

	client, err := generativelanguage.NewGenerativeClient(ctx)
	if err != nil {
		return fmt.Errorf("creating generative client: %w", err)
	}
	defer client.Close()

	req := &generativelanguagepb.GenerateAnswerRequest{
		Model:       model,
		Contents:    contents,
		AnswerStyle: answerStyle,
		GroundingSource: &generativelanguagepb.GenerateAnswerRequest_InlinePassages{
			InlinePassages: inlinePassages,
		},
	}

	resp, err := client.GenerateAnswer(ctx, req)
	if err != nil {
		return fmt.Errorf("generating answer with model %q: %w", modelID, err)
	}

	if resp.GetAnswer() != nil && resp.GetAnswer().GetContent() != nil {
		for _, part := range resp.GetAnswer().GetContent().GetParts() {
			fmt.Fprintf(w, "%s", part.GetText())
		}
		fmt.Fprintln(w)
	}

	return nil
}

// [END generativelanguage_v1alpha_generativeservice_generate_answer]