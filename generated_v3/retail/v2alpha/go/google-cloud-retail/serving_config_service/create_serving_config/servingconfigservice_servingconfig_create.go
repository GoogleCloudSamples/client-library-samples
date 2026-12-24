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

// [START retail_v2alpha_servingconfigservice_servingconfig_create]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
	"google.golang.org/api/option"
)

// createServingConfig creates a serving configuration in a catalog.
func createServingConfig(ctx context.Context, w io.Writer, locationID string, catalogID string, servingConfigID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s", projectID, locationID, catalogID)
	servingConfig := &retailpb.ServingConfig{
		Name:        fmt.Sprintf("%s/servingConfigs/%s", parent, servingConfigID),
		DisplayName: "example-search-serving-config",
		SolutionTypes: []retailpb.SolutionType{
			retailpb.SolutionType_SOLUTION_TYPE_SEARCH,
		},
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-retail.googleapis.com:443", locationID)))
	}

	client, err := retail.NewServingConfigClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating serving config client: %w", err)
	}
	defer client.Close()

	req := &retailpb.CreateServingConfigRequest{
		Parent:          parent,
		ServingConfig:   servingConfig,
		ServingConfigId: servingConfigID,
	}

	resp, err := client.CreateServingConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("creating serving config %q in catalog %q, project %q, location %q: %w", servingConfigID, catalogID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created serving config: %s\n", resp.GetName())
	return nil
}

// [END retail_v2alpha_servingconfigservice_servingconfig_create]