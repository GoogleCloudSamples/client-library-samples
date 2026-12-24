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

// [START documentai_v1_documentprocessorservice_evaluation_get]

import (
	"context"
	"fmt"
	"io"

	documentai "cloud.google.com/go/documentai/apiv1"
	"cloud.google.com/go/documentai/apiv1/documentaipb"
	"google.golang.org/api/option"
)

// getEvaluation retrieves an evaluation for a Document AI processor version.
func getEvaluation(ctx context.Context, w io.Writer, projectID string, locationID string, processorID string, processorVersionID string, evaluationID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/processors/%s/processorVersions/%s/evaluations/%s",
		projectID, locationID, processorID, processorVersionID, evaluationID)

	endpoint := fmt.Sprintf("%s-documentai.googleapis.com:443", locationID)
	client, err := documentai.NewDocumentProcessorClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("creating document processor client for project %q in location %q: %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &documentaipb.GetEvaluationRequest{
		Name: name,
	}

	evaluation, err := client.GetEvaluation(ctx, req)
	if err != nil {
		return fmt.Errorf("getting evaluation %q for processor version %q in project %q and location %q: %w", evaluationID, processorVersionID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved evaluation: %s\n", evaluation.GetName())
	if counters := evaluation.GetDocumentCounters(); counters != nil {
		fmt.Fprintf(w, "Evaluated documents count: %d\n", counters.GetEvaluatedDocumentsCount())
	}

	return nil
}

// [END documentai_v1_documentprocessorservice_evaluation_get]