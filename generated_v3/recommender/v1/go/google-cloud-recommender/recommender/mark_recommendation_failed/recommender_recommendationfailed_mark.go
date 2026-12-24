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

// [START recommender_v1_recommender_mark_recommendation_failed]

import (
	"context"
	"fmt"
	"io"

	recommender "cloud.google.com/go/recommender/apiv1"
	"cloud.google.com/go/recommender/apiv1/recommenderpb"
)

// markRecommendationFailed marks a recommendation's state as FAILED.
func markRecommendationFailed(ctx context.Context, w io.Writer, projectID string, locationID string, recommenderID string, recommendationID string) error {
	client, err := recommender.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating recommender client: %w", err)
	}
	defer client.Close()

	name := fmt.Sprintf("projects/%s/locations/%s/recommenders/%s/recommendations/%s", projectID, locationID, recommenderID, recommendationID)

	// Obtain the latest recommendation to acquire its etag before updating.
	recommendation, err := client.GetRecommendation(ctx, &recommenderpb.GetRecommendationRequest{
		Name: name,
	})
	if err != nil {
		return fmt.Errorf("getting recommendation %q in project %q, location %q: %w", recommendationID, projectID, locationID, err)
	}

	etag := recommendation.GetEtag()
	stateMetadata := map[string]string{
		"failure_reason": "resource_not_found",
	}

	req := &recommenderpb.MarkRecommendationFailedRequest{
		Name:          name,
		StateMetadata: stateMetadata,
		Etag:          etag,
	}

	resp, err := client.MarkRecommendationFailed(ctx, req)
	if err != nil {
		return fmt.Errorf("marking recommendation %q as failed in project %q, location %q: %w", recommendationID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Marked recommendation: %s\n", resp.GetName())
	return nil
}

// [END recommender_v1_recommender_mark_recommendation_failed]