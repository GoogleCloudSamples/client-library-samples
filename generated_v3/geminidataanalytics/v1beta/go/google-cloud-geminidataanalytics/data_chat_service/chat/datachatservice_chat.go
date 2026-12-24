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

// [START geminidataanalytics_v1beta_datachatservice_chat]

import (
	"context"
	"fmt"
	"io"

	geminidataanalytics "cloud.google.com/go/geminidataanalytics/apiv1beta"
	geminidataanalyticspb "cloud.google.com/go/geminidataanalytics/apiv1beta/geminidataanalyticspb"
)

// chat sends a natural language query to the Gemini Data Analytics service.
func chat(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	messages := []*geminidataanalyticspb.Message{
		{
			Kind: &geminidataanalyticspb.Message_UserMessage{
				UserMessage: &geminidataanalyticspb.UserMessage{
					Kind: &geminidataanalyticspb.UserMessage_Text{
						Text: "What are the top 5 products by revenue?",
					},
				},
			},
		},
	}

	client, err := geminidataanalytics.NewDataChatClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataChatClient: %w", err)
	}
	defer client.Close()

	req := &geminidataanalyticspb.ChatRequest{
		Parent:   parent,
		Messages: messages,
		ContextProvider: &geminidataanalyticspb.ChatRequest_InlineContext{
			InlineContext: &geminidataanalyticspb.Context{
				DatasourceReferences: &geminidataanalyticspb.DatasourceReferences{
					References: &geminidataanalyticspb.DatasourceReferences_Bq{
						Bq: &geminidataanalyticspb.BigQueryTableReferences{
							TableReferences: []*geminidataanalyticspb.BigQueryTableReference{
								{
									ProjectId: "bigquery-public-data",
									DatasetId: "thelook_ecommerce",
									TableId:   "order_items",
								},
							},
						},
					},
				},
			},
		},
	}

	stream, err := client.Chat(ctx, req)
	if err != nil {
		return fmt.Errorf("Chat: %w", err)
	}

	for {
		resp, err := stream.Recv()
		if err == io.EOF {
			break
		}
		if err != nil {
			return fmt.Errorf("Chat stream.Recv: %w", err)
		}
		fmt.Fprintf(w, "Chat response: %v\n", resp)
	}
	return nil
}

// [END geminidataanalytics_v1beta_datachatservice_chat]
