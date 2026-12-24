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

// [START dialogflow_v3beta1_examples_example_update]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateExample updates an existing playbook example using the UpdateExample method.
func updateExample(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, playbookID string, exampleID string) error {
	exampleResourceName := fmt.Sprintf("projects/%s/locations/%s/agents/%s/playbooks/%s/examples/%s",
		projectID, locationID, agentID, playbookID, exampleID)

	example := &cxpb.Example{
		Name:        exampleResourceName,
		DisplayName: "Updated Example Display Name",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewExamplesClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewExamplesClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.UpdateExampleRequest{
		Example:    example,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateExample(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateExample failed: %w", err)
	}

	fmt.Fprintf(w, "Updated example: %s\n", resp.GetName())
	return nil
}

// [END dialogflow_v3beta1_examples_example_update]