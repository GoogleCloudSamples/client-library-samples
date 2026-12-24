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

// [START dialogflow_v3beta1_flows_flow_update]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	"cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateFlow updates an existing flow using the UpdateFlow method.
func updateFlow(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, flowID string) error {
	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewFlowsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating FlowsClient: %w", err)
	}
	defer client.Close()

	flow := &cxpb.Flow{
		Name:        fmt.Sprintf("projects/%s/locations/%s/agents/%s/flows/%s", projectID, locationID, agentID, flowID),
		Description: "Updated flow description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	req := &cxpb.UpdateFlowRequest{
		Flow:       flow,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateFlow(ctx, req)
	if err != nil {
		return fmt.Errorf("updating flow %q in agent %q, location %q, project %q: %w", flowID, agentID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated flow: %s\n", resp.GetName())
	return nil
}

// [END dialogflow_v3beta1_flows_flow_update]