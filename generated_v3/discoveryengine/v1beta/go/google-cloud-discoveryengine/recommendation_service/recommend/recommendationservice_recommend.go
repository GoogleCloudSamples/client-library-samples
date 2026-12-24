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

// [START discoveryengine_v1beta_recommendationservice_recommend]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
)

// Use the Recommend method.
func recommend(ctx context.Context, w io.Writer, projectID string, collectionID string, locationID string, engineID string, servingConfigID string) error {
	servingConfig := fmt.Sprintf("projects/%s/locations/%s/collections/%s/engines/%s/servingConfigs/%s",
		projectID, locationID, collectionID, engineID, servingConfigID)

	userEvent := &discoveryenginepb.UserEvent{
		EventType:    "view-item",
		UserPseudoId: "example-visitor",
		Documents: []*discoveryenginepb.DocumentInfo{
			{
				DocumentDescriptor: &discoveryenginepb.DocumentInfo_Id{
					Id: "example-document",
				},
			},
		},
	}

	client, err := discoveryengine.NewRecommendationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewRecommendationClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.RecommendRequest{
		ServingConfig: servingConfig,
		UserEvent:     userEvent,
		ValidateOnly:  true,
	}

	resp, err := client.Recommend(ctx, req)
	if err != nil {
		return fmt.Errorf("Recommend failed: %w", err)
	}

	fmt.Fprintf(w, "Recommendation results:\n")
	for _, result := range resp.GetResults() {
		fmt.Fprintf(w, "Document ID: %s\n", result.GetId())
	}

	return nil
}

// [END discoveryengine_v1beta_recommendationservice_recommend]