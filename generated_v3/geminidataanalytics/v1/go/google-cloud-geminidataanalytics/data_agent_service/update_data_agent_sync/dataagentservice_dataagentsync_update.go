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

// [START geminidataanalytics_v1_dataagentservice_dataagentsync_update]

import (
	"context"
	"fmt"
	"io"

	geminidataanalytics "cloud.google.com/go/geminidataanalytics/apiv1"
	geminidataanalyticspb "cloud.google.com/go/geminidataanalytics/apiv1/geminidataanalyticspb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateDataAgentSync updates an existing DataAgent resource synchronously.
func updateDataAgentSync(ctx context.Context, w io.Writer, projectID string, locationID string, dataAgentID string) error {
	dataAgent := &geminidataanalyticspb.DataAgent{
		Name:        fmt.Sprintf("projects/%s/locations/%s/dataAgents/%s", projectID, locationID, dataAgentID),
		Description: "Updated description for the DataAgent",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := geminidataanalytics.NewDataAgentClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataAgentClient failed: %w", err)
	}
	defer client.Close()

	req := &geminidataanalyticspb.UpdateDataAgentRequest{
		DataAgent:  dataAgent,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateDataAgentSync(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateDataAgentSync failed: %w", err)
	}

	fmt.Fprintf(w, "Updated DataAgent: %s\n", resp.GetName())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Create Time: %s\n", resp.GetCreateTime().AsTime().String())
	}
	fmt.Fprintf(w, "Description: %s\n", resp.GetDescription())
	fmt.Fprintf(w, "Display Name: %s\n", resp.GetDisplayName())
	return nil
}

// [END geminidataanalytics_v1_dataagentservice_dataagentsync_update]