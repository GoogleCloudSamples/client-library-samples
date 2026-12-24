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

// [START contactcenterinsights_v1_contactcenterinsights_ingest_conversations]

import (
	"context"
	"fmt"
	"io"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
)

// ingestConversations imports conversations into Contact Center Insights.
func ingestConversations(ctx context.Context, w io.Writer, projectID string, locationID string, bucketURI string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := contactcenterinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	gcsSource := &contactcenterinsightspb.IngestConversationsRequest_GcsSource{
		BucketUri:        bucketURI,
		BucketObjectType: contactcenterinsightspb.IngestConversationsRequest_GcsSource_TRANSCRIPT,
	}

	transcriptConfig := &contactcenterinsightspb.IngestConversationsRequest_TranscriptObjectConfig{
		Medium: contactcenterinsightspb.Conversation_CHAT,
	}

	req := &contactcenterinsightspb.IngestConversationsRequest{
		Parent: parent,
		Source: &contactcenterinsightspb.IngestConversationsRequest_GcsSource_{
			GcsSource: gcsSource,
		},
		ObjectConfig: &contactcenterinsightspb.IngestConversationsRequest_TranscriptObjectConfig_{
			TranscriptObjectConfig: transcriptConfig,
		},
	}

	op, err := client.IngestConversations(ctx, req)
	if err != nil {
		return fmt.Errorf("IngestConversations failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Ingested conversations successfully: %v\n", resp)
	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_ingest_conversations]