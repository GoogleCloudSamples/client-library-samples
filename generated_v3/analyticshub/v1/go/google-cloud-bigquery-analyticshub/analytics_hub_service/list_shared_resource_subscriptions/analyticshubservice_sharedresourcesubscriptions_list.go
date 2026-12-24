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

// [START analyticshub_v1_analyticshubservice_sharedresourcesubscriptions_list]

import (
	"context"
	"fmt"
	"io"

	analyticshub "cloud.google.com/go/bigquery/analyticshub/apiv1"
	"cloud.google.com/go/bigquery/analyticshub/apiv1/analyticshubpb"
	"google.golang.org/api/iterator"
)

// listSharedResourceSubscriptions lists subscriptions to a shared resource such as a Data Exchange.
func listSharedResourceSubscriptions(ctx context.Context, w io.Writer, projectID string, locationID string, dataExchangeID string) error {
	resource := fmt.Sprintf("projects/%s/locations/%s/dataExchanges/%s", projectID, locationID, dataExchangeID)

	client, err := analyticshub.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating analyticshub client in project %q: %w", projectID, err)
	}
	defer client.Close()

	req := &analyticshubpb.ListSharedResourceSubscriptionsRequest{
		Resource: resource,
	}

	it := client.ListSharedResourceSubscriptions(ctx, req)
	var count int
	for {
		sub, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing shared resource subscriptions for resource %q in project %q, location %q: %w", resource, projectID, locationID, err)
		}
		fmt.Fprintf(w, "Subscription: %s\n", sub.GetName())
		count++
	}

	fmt.Fprintf(w, "Listed %d subscription(s) for %s\n", count, resource)
	return nil
}

// [END analyticshub_v1_analyticshubservice_sharedresourcesubscriptions_list]