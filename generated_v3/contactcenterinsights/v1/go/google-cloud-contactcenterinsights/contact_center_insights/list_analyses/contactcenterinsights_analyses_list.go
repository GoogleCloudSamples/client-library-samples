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

// [START contactcenterinsights_v1_contactcenterinsights_analyses_list]

import (
	"context"
	"fmt"
	"io"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
	"google.golang.org/api/iterator"
)

// listAnalyses lists all analyses for a conversation.
func listAnalyses(ctx context.Context, w io.Writer, projectID string, locationID string, conversationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/conversations/%s", projectID, locationID, conversationID)

	client, err := contactcenterinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.ListAnalysesRequest{
		Parent: parent,
	}

	it := client.ListAnalyses(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListAnalyses next failed: %w", err)
		}

		fmt.Fprintf(w, "Analysis name: %s\n", resp.GetName())
	}

	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_analyses_list]