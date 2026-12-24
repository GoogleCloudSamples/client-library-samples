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

// [START dialogflow_v3beta1_generators_generator_get]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// getGenerator retrieves an existing Dialogflow CX generator.
func getGenerator(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, generatorID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/generators/%s", projectID, locationID, agentID, generatorID)

	// Regional endpoints are required for locations other than global.
	var clientOpts []option.ClientOption
	if locationID != "" && locationID != "global" {
		endpoint := fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)
		clientOpts = append(clientOpts, option.WithEndpoint(endpoint))
	}

	client, err := dialogflow.NewGeneratorsClient(ctx, clientOpts...)
	if err != nil {
		return fmt.Errorf("NewGeneratorsClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.GetGeneratorRequest{
		Name: name,
	}

	generator, err := client.GetGenerator(ctx, req)
	if err != nil {
		return fmt.Errorf("GetGenerator failed: %w", err)
	}

	fmt.Fprintf(w, "Retrieved generator: %s (%s)\n", generator.GetName(), generator.GetDisplayName())

	return nil
}

// [END dialogflow_v3beta1_generators_generator_get]
