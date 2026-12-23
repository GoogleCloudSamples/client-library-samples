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

// [START contactcenterinsights_v1_contactcenterinsights_bulk_download_feedback_labels]

import (
	"context"
	"fmt"
	"io"
	"strings"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
)

// bulkDownloadFeedbackLabels downloads feedback labels in bulk to Cloud Storage.
func bulkDownloadFeedbackLabels(ctx context.Context, w io.Writer, projectID, locationID, bucketName string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := contactcenterinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("contactcenterinsights.NewClient: %w", err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.BulkDownloadFeedbackLabelsRequest{
		Parent:            parent,
		FeedbackLabelType: contactcenterinsightspb.BulkDownloadFeedbackLabelsRequest_QUALITY_AI,
		Destination: &contactcenterinsightspb.BulkDownloadFeedbackLabelsRequest_GcsDestination_{
			GcsDestination: &contactcenterinsightspb.BulkDownloadFeedbackLabelsRequest_GcsDestination{
				Format:    contactcenterinsightspb.BulkDownloadFeedbackLabelsRequest_GcsDestination_CSV,
				ObjectUri: fmt.Sprintf("gs://%s/feedback-labels", bucketName),
			},
		},
	}

	op, err := client.BulkDownloadFeedbackLabels(ctx, req)
	if err != nil {
		return fmt.Errorf("BulkDownloadFeedbackLabels: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		if op.Done() && strings.Contains(err.Error(), "unsupported result type <nil>") {
			fmt.Fprintf(w, "Bulk download completed for %s (destination: gs://%s/feedback-labels).\n", parent, bucketName)
			return nil
		}
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Bulk download completed: %v\n", resp)
	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_bulk_download_feedback_labels]
