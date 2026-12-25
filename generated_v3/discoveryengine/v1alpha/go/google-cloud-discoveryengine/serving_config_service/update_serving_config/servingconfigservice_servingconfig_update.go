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

// [START discoveryengine_v1alpha_servingconfigservice_servingconfig_update]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	"cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateServingConfig updates the display name of an existing Discovery Engine serving config.
func updateServingConfig(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, servingConfigID string) error {
	servingConfig := &discoveryenginepb.ServingConfig{
		Name:        fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/servingConfigs/%s", projectID, locationID, dataStoreID, servingConfigID),
		DisplayName: "Updated Serving Config Display Name",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	client, err := discoveryengine.NewServingConfigClient(ctx)
	if err != nil {
		return fmt.Errorf("NewServingConfigClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.UpdateServingConfigRequest{
		ServingConfig: servingConfig,
		UpdateMask:    updateMask,
	}

	resp, err := client.UpdateServingConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateServingConfig: %w", err)
	}

	fmt.Fprintf(w, "Updated serving config: %s\n", resp.GetName())
	return nil
}

// [END discoveryengine_v1alpha_servingconfigservice_servingconfig_update]