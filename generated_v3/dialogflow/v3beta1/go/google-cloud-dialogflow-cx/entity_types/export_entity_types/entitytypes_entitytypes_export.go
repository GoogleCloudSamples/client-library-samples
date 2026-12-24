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

// [START dialogflow_v3beta1_entitytypes_export_entity_types]

import (
	"context"
	"fmt"
	"io"

	dialogflow "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// exportEntityTypes exports the specified entity type from a Dialogflow CX agent inline.
func exportEntityTypes(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, entityTypeID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)
	entityTypes := fmt.Sprintf("projects/%s/locations/%s/agents/%s/entityTypes/%s", projectID, locationID, agentID, entityTypeID)
	entityTypesContentInline := true

	var clientOptions []option.ClientOption
	if locationID != "global" {
		clientOptions = append(clientOptions, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := dialogflow.NewEntityTypesClient(ctx, clientOptions...)
	if err != nil {
		return fmt.Errorf("NewEntityTypesClient failed: %w", err)
	}
	defer client.Close()

	req := &cxpb.ExportEntityTypesRequest{
		Parent: parent,
		EntityTypes: []string{
			entityTypes,
		},
		Destination: &cxpb.ExportEntityTypesRequest_EntityTypesContentInline{
			EntityTypesContentInline: entityTypesContentInline,
		},
	}

	op, err := client.ExportEntityTypes(ctx, req)
	if err != nil {
		return fmt.Errorf("ExportEntityTypes failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("failed to complete ExportEntityTypes operation: %w", err)
	}

	fmt.Fprintf(w, "Exported entity types: %v\n", resp)
	return nil
}

// [END dialogflow_v3beta1_entitytypes_export_entity_types]