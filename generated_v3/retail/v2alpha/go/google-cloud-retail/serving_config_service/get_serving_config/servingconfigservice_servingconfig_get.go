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

// [START retail_v2alpha_servingconfigservice_servingconfig_get]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	"cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// getServingConfig retrieves a serving config by its resource name.
func getServingConfig(ctx context.Context, w io.Writer, locationID string, catalogID string, servingConfigID string, projectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/servingConfigs/%s", projectID, locationID, catalogID, servingConfigID)

	client, err := retail.NewServingConfigClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ServingConfigClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.GetServingConfigRequest{
		Name: name,
	}

	resp, err := client.GetServingConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("getting serving config %q in project %q and location %q: %w", servingConfigID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved serving config: %s\n", resp.GetName())
	fmt.Fprintf(w, "Display name: %s\n", resp.GetDisplayName())
	fmt.Fprintf(w, "Model ID: %s\n", resp.GetModelId())

	return nil
}

// [END retail_v2alpha_servingconfigservice_servingconfig_get]