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

// [START analyticshub_v1_analyticshubservice_subscription_delete]

import (
	"context"
	"fmt"
	"io"

	analyticshub "cloud.google.com/go/bigquery/analyticshub/apiv1"
	analyticshubpb "cloud.google.com/go/bigquery/analyticshub/apiv1/analyticshubpb"
)

// deleteSubscription deletes an existing Analytics Hub subscription.
func deleteSubscription(ctx context.Context, w io.Writer, projectID string, locationID string, subscriptionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/subscriptions/%s", projectID, locationID, subscriptionID)

	client, err := analyticshub.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("analyticshub.NewClient: %w", err)
	}
	defer client.Close()

	req := &analyticshubpb.DeleteSubscriptionRequest{
		Name: name,
	}

	op, err := client.DeleteSubscription(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteSubscription: %w", err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Deleted subscription: %s\n", name)
	return nil
}

// [END analyticshub_v1_analyticshubservice_subscription_delete]