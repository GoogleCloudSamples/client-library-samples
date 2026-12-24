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

// [START contactcenterinsights_v1_contactcenterinsights_feedbacklabel_get]

import (
	"context"
	"fmt"
	"io"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
)

// getFeedbackLabel retrieves an existing feedback label for a conversation.
func getFeedbackLabel(ctx context.Context, w io.Writer, projectID string, locationID string, conversationID string, feedbackLabelID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/conversations/%s/feedbackLabels/%s", projectID, locationID, conversationID, feedbackLabelID)

	client, err := contactcenterinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.GetFeedbackLabelRequest{
		Name: name,
	}

	feedbackLabel, err := client.GetFeedbackLabel(ctx, req)
	if err != nil {
		return fmt.Errorf("GetFeedbackLabel: %w", err)
	}

	fmt.Fprintf(w, "Retrieved feedback label: %s\n", feedbackLabel.GetName())
	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_feedbacklabel_get]