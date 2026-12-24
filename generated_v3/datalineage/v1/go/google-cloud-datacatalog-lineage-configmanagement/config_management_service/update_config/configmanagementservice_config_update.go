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

// [START datalineage_v1_configmanagementservice_config_update]

import (
	"context"
	"fmt"
	"io"

	datalineage "cloud.google.com/go/datacatalog/lineage/configmanagement/apiv1"
	"cloud.google.com/go/datacatalog/lineage/configmanagement/apiv1/configmanagementpb"
	"google.golang.org/protobuf/proto"
)

// updateConfig updates the Data Lineage configuration for a project.
func updateConfig(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	client, err := datalineage.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("datalineage.NewClient: %w", err)
	}
	defer client.Close()

	name := fmt.Sprintf("projects/%s/locations/%s/config", projectID, locationID)
	getReq := &configmanagementpb.GetConfigRequest{
		Name: name,
	}

	config, err := client.GetConfig(ctx, getReq)
	if err != nil {
		return fmt.Errorf("client.GetConfig: %w", err)
	}

	// UpdateConfig performs a full replacement. Modify desired settings while
	// preserving the fetched etag to prevent concurrent overwrite collisions.
	rule := &configmanagementpb.Config_Ingestion_IngestionRule{
		IntegrationSelector: &configmanagementpb.Config_Ingestion_IngestionRule_IntegrationSelector{
			Integration: configmanagementpb.Config_Ingestion_IngestionRule_IntegrationSelector_DATAPROC,
		},
		LineageEnablement: &configmanagementpb.Config_Ingestion_IngestionRule_LineageEnablement{
			Enabled: proto.Bool(true),
		},
	}
	config.Ingestion = &configmanagementpb.Config_Ingestion{
		Rules: []*configmanagementpb.Config_Ingestion_IngestionRule{rule},
	}

	req := &configmanagementpb.UpdateConfigRequest{
		Config: config,
	}

	updatedConfig, err := client.UpdateConfig(ctx, req)
	if err != nil {
		return fmt.Errorf("client.UpdateConfig: %w", err)
	}

	fmt.Fprintf(w, "Updated configuration: %s\n", updatedConfig.GetName())
	return nil
}

// [END datalineage_v1_configmanagementservice_config_update]