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

// [START contactcenterinsights_v1_contactcenterinsights_tune_qa_scorecard_revision]

import (
	"context"
	"fmt"
	"io"
	"strings"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
	"google.golang.org/api/option"
)

// tuneQaScorecardRevision tunes a QA scorecard revision against feedback labels.
func tuneQaScorecardRevision(ctx context.Context, w io.Writer, projectID string, locationID string, qaScorecardID string, qaScorecardRevisionID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/qaScorecards/%s/revisions/%s", projectID, locationID, qaScorecardID, qaScorecardRevisionID)
	filter := fmt.Sprintf("qa_scorecard_id=\"%s\"", qaScorecardID)

	// Contact Center Insights is a regional service; specify the regional endpoint so operations poll correctly.
	endpoint := fmt.Sprintf("%s-contactcenterinsights.googleapis.com:443", locationID)
	client, err := contactcenterinsights.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("creating Contact Center Insights client for project %q (location: %q): %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.TuneQaScorecardRevisionRequest{
		Parent: parent,
		Filter: filter,
	}

	op, err := client.TuneQaScorecardRevision(ctx, req)
	if err != nil {
		return fmt.Errorf("tuning QA scorecard revision %q in project %q (location: %q): %w", qaScorecardRevisionID, projectID, locationID, err)
	}

	// Wait for the long-running operation to complete. TuneQaScorecardRevision returns
	// an empty response message which the LRO client may report as an unsupported nil result.
	if _, err := op.Wait(ctx); err != nil {
		if !op.Done() || !strings.Contains(err.Error(), "unsupported result type") {
			return fmt.Errorf("waiting for tuning QA scorecard revision %q in project %q (location: %q): %w", qaScorecardRevisionID, projectID, locationID, err)
		}
	}

	fmt.Fprintf(w, "Tuned QA scorecard revision: %s\n", parent)
	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_tune_qa_scorecard_revision]