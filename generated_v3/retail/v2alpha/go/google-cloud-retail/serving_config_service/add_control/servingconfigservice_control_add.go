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

// [START retail_v2alpha_servingconfigservice_add_control]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// addControl adds an existing control to a serving configuration in Google Cloud Retail.
func addControl(ctx context.Context, w io.Writer, locationID string, catalogID string, servingConfigID string, controlID string, projectID string) error {
	servingConfig := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/servingConfigs/%s", projectID, locationID, catalogID, servingConfigID)

	client, err := retail.NewServingConfigClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ServingConfigClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.AddControlRequest{
		ServingConfig: servingConfig,
		ControlId:     controlID,
	}

	resp, err := client.AddControl(ctx, req)
	if err != nil {
		return fmt.Errorf("adding control %q to serving config %q in project %q: %w", controlID, servingConfigID, projectID, err)
	}

	fmt.Fprintf(w, "Added control %q to serving config: %s\n", controlID, resp.GetName())

	return nil
}

// [END retail_v2alpha_servingconfigservice_add_control]