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

// [START geminidataanalytics_v1_dataagentservice_dataagent_create]

import (
	"context"
	"fmt"
	"io"

	geminidataanalytics "cloud.google.com/go/geminidataanalytics/apiv1"
	geminidataanalyticspb "cloud.google.com/go/geminidataanalytics/apiv1/geminidataanalyticspb"
)

// createDataAgent creates a new DataAgent in the specified project and location.
func createDataAgent(ctx context.Context, w io.Writer, projectID string, locationID string, dataAgentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	dataAgent := &geminidataanalyticspb.DataAgent{
		DisplayName: "Example Data Agent",
		Description: "Example description for data agent",
	}

	client, err := geminidataanalytics.NewDataAgentClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataAgentClient failed: %w", err)
	}
	defer client.Close()

	req := &geminidataanalyticspb.CreateDataAgentRequest{
		Parent:      parent,
		DataAgentId: dataAgentID,
		DataAgent:   dataAgent,
	}

	op, err := client.CreateDataAgent(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateDataAgent failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created data agent: %s\n", resp.GetName())
	return nil
}

// [END geminidataanalytics_v1_dataagentservice_dataagent_create]