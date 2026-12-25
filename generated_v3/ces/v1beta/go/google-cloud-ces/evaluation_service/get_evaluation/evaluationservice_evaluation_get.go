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

// [START ces_v1beta_evaluationservice_evaluation_get]

import (
	"context"
	"fmt"
	"io"

	ces "cloud.google.com/go/ces/apiv1beta"
	cespb "cloud.google.com/go/ces/apiv1beta/cespb"
)

// getEvaluation retrieves an evaluation resource using the EvaluationService.
func getEvaluation(ctx context.Context, w io.Writer, projectID string, locationID string, appID string, evaluationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/apps/%s/evaluations/%s", projectID, locationID, appID, evaluationID)

	client, err := ces.NewEvaluationClient(ctx)
	if err != nil {
		return fmt.Errorf("creating EvaluationClient: %w", err)
	}
	defer client.Close()

	req := &cespb.GetEvaluationRequest{
		Name: name,
	}

	resp, err := client.GetEvaluation(ctx, req)
	if err != nil {
		return fmt.Errorf("getting evaluation %q in app %q, location %q, project %q: %w", evaluationID, appID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved evaluation: %s\n", resp.GetName())

	return nil
}

// [END ces_v1beta_evaluationservice_evaluation_get]