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

// [START analyticshub_v1_analyticshubservice_listing_update]

import (
	"context"
	"fmt"
	"io"

	analyticshub "cloud.google.com/go/bigquery/analyticshub/apiv1"
	analyticshubpb "cloud.google.com/go/bigquery/analyticshub/apiv1/analyticshubpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateListing updates the description of an existing listing in Analytics Hub.
func updateListing(ctx context.Context, w io.Writer, projectID string, locationID string, dataExchangeID string, listingID string) error {
	client, err := analyticshub.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Analytics Hub client: %w", err)
	}
	defer client.Close()

	listingName := fmt.Sprintf("projects/%s/locations/%s/dataExchanges/%s/listings/%s", projectID, locationID, dataExchangeID, listingID)

	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}
	listing := &analyticshubpb.Listing{
		Name:        listingName,
		Description: "Updated listing description",
	}

	req := &analyticshubpb.UpdateListingRequest{
		UpdateMask: updateMask,
		Listing:    listing,
	}

	res, err := client.UpdateListing(ctx, req)
	if err != nil {
		return fmt.Errorf("updating listing %q in data exchange %q (project %q, location %q): %w", listingID, dataExchangeID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated listing: %s\n", res.GetName())
	return nil
}

// [END analyticshub_v1_analyticshubservice_listing_update]