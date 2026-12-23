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

// [START discoveryengine_v1alpha_controlservice_control_create]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	"cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
)

// createControl creates a search control in the specified data store.
func createControl(ctx context.Context, w io.Writer, locationID string, dataStoreID string, controlID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s", projectID, locationID, dataStoreID)

	control := &discoveryenginepb.Control{
		DisplayName:  "Sample Control",
		SolutionType: discoveryenginepb.SolutionType_SOLUTION_TYPE_SEARCH,
		UseCases: []discoveryenginepb.SearchUseCase{
			discoveryenginepb.SearchUseCase_SEARCH_USE_CASE_SEARCH,
		},
		Action: &discoveryenginepb.Control_SynonymsAction_{
			SynonymsAction: &discoveryenginepb.Control_SynonymsAction{
				Synonyms: []string{"sample", "example"},
			},
		},
	}

	client, err := discoveryengine.NewControlClient(ctx)
	if err != nil {
		return fmt.Errorf("NewControlClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.CreateControlRequest{
		Parent:    parent,
		Control:   control,
		ControlId: controlID,
	}

	resp, err := client.CreateControl(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateControl: %w", err)
	}

	fmt.Fprintf(w, "Created control: %s\n", resp.GetName())
	return nil
}

// [END discoveryengine_v1alpha_controlservice_control_create]