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

// [START contactcenterinsights_v1_contactcenterinsights_deploy_qa_scorecard_revision]

import (
	"context"
	"fmt"
	"io"
	"time"

	contactcenterinsights "cloud.google.com/go/contactcenterinsights/apiv1"
	contactcenterinsightspb "cloud.google.com/go/contactcenterinsights/apiv1/contactcenterinsightspb"
	"google.golang.org/grpc/codes"
	"google.golang.org/grpc/status"
)

// deployQaScorecardRevision deploys a revision of a QA scorecard.
func deployQaScorecardRevision(ctx context.Context, w io.Writer, projectID string, locationID string, qaScorecardID string, revisionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/qaScorecards/%s/revisions/%s", projectID, locationID, qaScorecardID, revisionID)

	client, err := contactcenterinsights.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient: %w", err)
	}
	defer client.Close()

	req := &contactcenterinsightspb.DeployQaScorecardRevisionRequest{
		Name: name,
	}

	// Scorecard revisions must be in the READY state before deployment.
	// Retry if the revision is still initializing.
	var resp *contactcenterinsightspb.QaScorecardRevision
	for attempt := 0; attempt < 30; attempt++ {
		resp, err = client.DeployQaScorecardRevision(ctx, req)
		if err == nil {
			break
		}
		if status.Code(err) == codes.FailedPrecondition {
			select {
			case <-ctx.Done():
				return fmt.Errorf("DeployQaScorecardRevision: %w", ctx.Err())
			case <-time.After(2 * time.Second):
			}
			continue
		}
		return fmt.Errorf("DeployQaScorecardRevision: %w", err)
	}
	if err != nil {
		return fmt.Errorf("DeployQaScorecardRevision: %w", err)
	}

	fmt.Fprintf(w, "Deployed QA scorecard revision: %s\n", resp.GetName())
	return nil
}

// [END contactcenterinsights_v1_contactcenterinsights_deploy_qa_scorecard_revision]