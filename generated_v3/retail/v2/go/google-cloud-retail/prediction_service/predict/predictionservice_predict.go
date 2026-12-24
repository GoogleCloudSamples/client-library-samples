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

// [START retail_v2_predictionservice_predict]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2"
	"cloud.google.com/go/retail/apiv2/retailpb"
)

// predict generates product recommendations using a serving configuration.
func predict(ctx context.Context, w io.Writer, servingConfigID string, projectID string, locationID string, catalogID string) error {
	placement := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/servingConfigs/%s", projectID, locationID, catalogID, servingConfigID)
	userEvent := &retailpb.UserEvent{
		EventType: "home-page-view",
		VisitorId: "example-visitor-id",
	}

	client, err := retail.NewPredictionClient(ctx)
	if err != nil {
		return fmt.Errorf("creating PredictionClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.PredictRequest{
		Placement: placement,
		UserEvent: userEvent,
	}

	resp, err := client.Predict(ctx, req)
	if err != nil {
		return fmt.Errorf("predicting with serving config %q in location %q and project %q: %w", servingConfigID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Prediction results for placement %s:\n", placement)
	for _, result := range resp.GetResults() {
		fmt.Fprintf(w, "Recommended product ID: %s\n", result.GetId())
	}

	return nil
}

// [END retail_v2_predictionservice_predict]