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

// [START analyticshub_v1beta1_analyticshubservice_listing_update]

import (
	"context"
	"fmt"
	"io"

	analyticshub "cloud.google.com/go/bigquery/dataexchange/apiv1beta1"
	analyticshubpb "cloud.google.com/go/bigquery/dataexchange/apiv1beta1/dataexchangepb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateListing updates an existing listing in Analytics Hub.
func updateListing(ctx context.Context, w io.Writer, projectID string, locationID string, dataExchangeID string, listingID string) error {
	listing := &analyticshubpb.Listing{
		Name:        fmt.Sprintf("projects/%s/locations/%s/dataExchanges/%s/listings/%s", projectID, locationID, dataExchangeID, listingID),
		Description: "Updated listing description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := analyticshub.NewAnalyticsHubClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAnalyticsHubClient failed: %w", err)
	}
	defer client.Close()

	req := &analyticshubpb.UpdateListingRequest{
		UpdateMask: updateMask,
		Listing:    listing,
	}

	resp, err := client.UpdateListing(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateListing failed: %w", err)
	}

	fmt.Fprintf(w, "Updated listing: %s\n", resp.GetName())
	return nil
}

// [END analyticshub_v1beta1_analyticshubservice_listing_update]