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

// [START recommendationengine_v1beta1_predictionservice_predict]

import (
	"context"
	"fmt"
	"io"

	recommendationengine "cloud.google.com/go/recommendationengine/apiv1beta1"
	"cloud.google.com/go/recommendationengine/apiv1beta1/recommendationenginepb"
	"google.golang.org/api/iterator"
)

// predict requests real-time recommendations for a user event from a placement.
func predict(ctx context.Context, w io.Writer, projectID string, locationID string, placementID string) error {
	userEvent := &recommendationenginepb.UserEvent{
		EventType: "home-page-view",
		UserInfo: &recommendationenginepb.UserInfo{
			VisitorId: "visitor1",
		},
	}
	name := fmt.Sprintf("projects/%s/locations/%s/catalogs/default_catalog/eventStores/default_event_store/placements/%s", projectID, locationID, placementID)

	client, err := recommendationengine.NewPredictionClient(ctx)
	if err != nil {
		return fmt.Errorf("creating prediction client: %w", err)
	}
	defer client.Close()

	req := &recommendationenginepb.PredictRequest{
		Name:      name,
		UserEvent: userEvent,
	}

	it := client.Predict(ctx, req)
	var count int
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("getting prediction results for placement %q in project %q (location %q): %w", placementID, projectID, locationID, err)
		}
		count++
		fmt.Fprintf(w, "Prediction result: %v\n", resp)
	}

	if count == 0 {
		fmt.Fprintf(w, "Prediction completed with 0 results for placement %s\n", placementID)
	}

	return nil
}

// [END recommendationengine_v1beta1_predictionservice_predict]