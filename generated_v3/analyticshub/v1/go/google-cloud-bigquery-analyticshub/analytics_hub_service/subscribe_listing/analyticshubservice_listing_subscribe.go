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

// [START analyticshub_v1_analyticshubservice_subscribe_listing]

import (
	"context"
	"fmt"
	"io"

	analyticshub "cloud.google.com/go/bigquery/analyticshub/apiv1"
	"cloud.google.com/go/bigquery/analyticshub/apiv1/analyticshubpb"
)

// subscribeListing subscribes to an existing listing within an Analytics Hub data exchange.
func subscribeListing(ctx context.Context, w io.Writer, projectID string, locationID string, dataExchangeID string, listingID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataExchanges/%s/listings/%s", projectID, locationID, dataExchangeID, listingID)
	destinationDataset := &analyticshubpb.DestinationDataset{
		DatasetReference: &analyticshubpb.DestinationDatasetReference{
			ProjectId: projectID,
			DatasetId: "example_subscribed_dataset",
		},
		Location: locationID,
	}

	client, err := analyticshub.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("analyticshub.NewClient: %w", err)
	}
	defer client.Close()

	req := &analyticshubpb.SubscribeListingRequest{
		Name: name,
		Destination: &analyticshubpb.SubscribeListingRequest_DestinationDataset{
			DestinationDataset: destinationDataset,
		},
	}

	resp, err := client.SubscribeListing(ctx, req)
	if err != nil {
		return fmt.Errorf("SubscribeListing: %w", err)
	}

	fmt.Fprintf(w, "Subscribed to listing: %s\n", resp.GetSubscription().GetName())
	return nil
}

// [END analyticshub_v1_analyticshubservice_subscribe_listing]