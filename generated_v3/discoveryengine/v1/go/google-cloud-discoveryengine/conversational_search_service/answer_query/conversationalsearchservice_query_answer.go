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

// [START discoveryengine_v1_conversationalsearchservice_answer_query]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	"cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
)

// answerQuery generates an answer to a query using the Conversational Search Service.
func answerQuery(ctx context.Context, w io.Writer, projectID string, engineID string, locationID string) error {
	servingConfig := fmt.Sprintf("projects/%s/locations/%s/collections/default_collection/engines/%s/servingConfigs/default_serving_config", projectID, locationID, engineID)
	query := &discoveryenginepb.Query{
		Content: &discoveryenginepb.Query_Text{
			Text: "How do I return an item?",
		},
	}

	client, err := discoveryengine.NewConversationalSearchClient(ctx)
	if err != nil {
		return fmt.Errorf("NewConversationalSearchClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.AnswerQueryRequest{
		ServingConfig: servingConfig,
		Query:         query,
	}

	resp, err := client.AnswerQuery(ctx, req)
	if err != nil {
		return fmt.Errorf("AnswerQuery failed: %w", err)
	}

	fmt.Fprintf(w, "Answer: %s\n", resp.GetAnswer().GetAnswerText())

	return nil
}

// [END discoveryengine_v1_conversationalsearchservice_answer_query]