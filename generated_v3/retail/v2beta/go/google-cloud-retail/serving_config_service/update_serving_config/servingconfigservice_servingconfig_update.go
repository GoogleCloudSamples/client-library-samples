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

// [START retail_v2beta_servingconfigservice_servingconfig_update]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2beta"
	retailpb "cloud.google.com/go/retail/apiv2beta/retailpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateServingConfig updates a serving config in the specified catalog using a field mask.
func updateServingConfig(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string, servingConfigID string) error {
	servingConfig := &retailpb.ServingConfig{
		Name:        fmt.Sprintf("projects/%s/locations/%s/catalogs/%s/servingConfigs/%s", projectID, locationID, catalogID, servingConfigID),
		DisplayName: "Updated Serving Config Display Name",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	client, err := retail.NewServingConfigClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ServingConfigClient: %w", err)
	}
	defer client.Close()

	req := &retailpb.UpdateServingConfigRequest{
		ServingConfig: servingConfig,
		UpdateMask:    updateMask,
	}

	resp, err := client.UpdateServingConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("updating serving config %q in project %q, location %q, catalog %q: %w", servingConfigID, projectID, locationID, catalogID, err)
	}

	fmt.Fprintf(w, "Updated serving config: %s\n", resp.GetName())

	return nil
}

// [END retail_v2beta_servingconfigservice_servingconfig_update]