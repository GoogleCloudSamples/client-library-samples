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

// [START dialogflow_v3_flows_flowvalidationresult_get]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// getFlowValidationResult retrieves the validation result for a specified Dialogflow CX flow.
func getFlowValidationResult(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, flowID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/flows/%s/validationResult", projectID, locationID, agentID, flowID)

	// Dialogflow CX regional endpoints require the regional API endpoint.
	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}
	client, err := dialogflow.NewFlowsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewFlowsClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.GetFlowValidationResultRequest{
		Name: name,
	}

	result, err := client.GetFlowValidationResult(ctx, req)
	if err != nil {
		return fmt.Errorf("GetFlowValidationResult: %w", err)
	}

	fmt.Fprintf(w, "Validation result: %s\n", result.GetName())
	for _, msg := range result.GetValidationMessages() {
		fmt.Fprintf(w, "- Severity %s: %s\n", msg.GetSeverity(), msg.GetDetail())
	}

	return nil
}

// [END dialogflow_v3_flows_flowvalidationresult_get]