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

// [START contactcenterinsights_v1_contactcenterinsights_analysis_create]

import (
	"context"
	"fmt"
	"io"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
)

// createAnalysis creates and executes an analysis on an existing conversation.
func createAnalysis(ctx context.Context, w io.Writer, projectID string, locationID string, conversationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/conversations/%s", projectID, locationID, conversationID)
	analysis := &contactcenterinsightspb.Analysis{}

	client, err := contactcenterinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating contact center insights client: %w", err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.CreateAnalysisRequest{
		Parent:   parent,
		Analysis: analysis,
	}

	op, err := client.CreateAnalysis(ctx, req)
	if err != nil {
		return fmt.Errorf("creating analysis for conversation %q in project %q and location %q: %w", conversationID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for analysis creation for conversation %q in project %q and location %q: %w", conversationID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created analysis: %s\n", resp.GetName())
	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_analysis_create]