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

// [START contactcenterinsights_v1_contactcenterinsights_bulk_upload_feedback_labels]

import (
	"context"
	"fmt"
	"io"
	"strings"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	"cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
)

// bulkUploadFeedbackLabels uploads feedback labels in bulk from a Cloud Storage CSV file.
func bulkUploadFeedbackLabels(ctx context.Context, w io.Writer, projectID string, locationID string, gcsObjectURI string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	gcsSource := &contactcenterinsightspb.BulkUploadFeedbackLabelsRequest_GcsSource{
		Format:    contactcenterinsightspb.BulkUploadFeedbackLabelsRequest_GcsSource_CSV,
		ObjectUri: gcsObjectURI,
	}

	client, err := contactcenterinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.BulkUploadFeedbackLabelsRequest{
		Parent: parent,
		Source: &contactcenterinsightspb.BulkUploadFeedbackLabelsRequest_GcsSource_{
			GcsSource: gcsSource,
		},
	}

	op, err := client.BulkUploadFeedbackLabels(ctx, req)
	if err != nil {
		return fmt.Errorf("BulkUploadFeedbackLabels failed: %w", err)
	}

	_, err = op.Wait(ctx)
	if err != nil {
		if !op.Done() || !strings.Contains(err.Error(), "unsupported result type <nil>") {
			return fmt.Errorf("Wait failed: %w", err)
		}
	}

	meta, metaErr := op.Metadata()
	if metaErr == nil && meta != nil {
		if len(meta.GetPartialErrors()) > 0 {
			return fmt.Errorf("BulkUploadFeedbackLabels completed with partial errors: %v", meta.GetPartialErrors())
		}
		stats := meta.GetUploadStats()
		fmt.Fprintf(w, "Bulk upload feedback labels completed: operation=%s, processed=%d, failed_validation=%d, successful_upload=%d\n",
			op.Name(),
			stats.GetProcessedObjectCount(),
			stats.GetFailedValidationCount(),
			stats.GetSuccessfulUploadCount())
	} else {
		fmt.Fprintf(w, "Bulk upload feedback labels completed: operation=%s\n", op.Name())
	}
	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_bulk_upload_feedback_labels]
