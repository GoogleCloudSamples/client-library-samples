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

// [START discoveryengine_v1alpha_engineservice_engine_get]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
)

// getEngine retrieves an engine by its resource name.
func getEngine(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, engineID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/collections/%s/engines/%s", projectID, locationID, collectionID, engineID)

	client, err := discoveryengine.NewEngineClient(ctx)
	if err != nil {
		return fmt.Errorf("NewEngineClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.GetEngineRequest{
		Name: name,
	}

	resp, err := client.GetEngine(ctx, req)
	if err != nil {
		return fmt.Errorf("GetEngine: %w", err)
	}

	fmt.Fprintf(w, "Retrieved engine: %s\n", resp.GetName())
	fmt.Fprintf(w, "Display name: %s\n", resp.GetDisplayName())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation time: %s\n", resp.GetCreateTime().AsTime().Format("2006-01-02T15:04:05Z07:00"))
	}
	fmt.Fprintf(w, "Solution type: %s\n", resp.GetSolutionType().String())
	return nil
}

// [END discoveryengine_v1alpha_engineservice_engine_get]