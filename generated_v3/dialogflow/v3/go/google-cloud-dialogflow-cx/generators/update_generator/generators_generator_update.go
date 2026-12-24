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

// [START dialogflow_v3_generators_generator_update]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	"cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateGenerator updates the display name of an existing generator in Dialogflow CX.
func updateGenerator(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, generatorID string) error {
	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewGeneratorsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating GeneratorsClient: %w", err)
	}
	defer client.Close()

	generator := &cxpb.Generator{
		Name:        fmt.Sprintf("projects/%s/locations/%s/agents/%s/generators/%s", projectID, locationID, agentID, generatorID),
		DisplayName: "Updated Example Generator",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	req := &cxpb.UpdateGeneratorRequest{
		Generator:  generator,
		UpdateMask: updateMask,
	}

	res, err := client.UpdateGenerator(ctx, req)
	if err != nil {
		return fmt.Errorf("updating generator %q in agent %q (project %q, location %q): %w", generatorID, agentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated generator: %s\n", res.GetName())
	return nil
}

// [END dialogflow_v3_generators_generator_update]