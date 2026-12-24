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

// [START discoveryengine_v1beta_servingconfigservice_servingconfig_create]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
)

// createServingConfig creates a serving configuration for a data store in Discovery Engine.
func createServingConfig(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, servingConfigID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s", projectID, locationID, dataStoreID)
	servingConfig := &discoveryenginepb.ServingConfig{
		DisplayName:  "Default Search Serving Config",
		SolutionType: discoveryenginepb.SolutionType_SOLUTION_TYPE_SEARCH,
	}

	client, err := discoveryengine.NewServingConfigClient(ctx)
	if err != nil {
		return fmt.Errorf("NewServingConfigClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.CreateServingConfigRequest{
		Parent:          parent,
		ServingConfig:   servingConfig,
		ServingConfigId: servingConfigID,
	}

	resp, err := client.CreateServingConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateServingConfig: %w", err)
	}

	fmt.Fprintf(w, "Created serving config: %s\n", resp.GetName())
	return nil
}

// [END discoveryengine_v1beta_servingconfigservice_servingconfig_create]