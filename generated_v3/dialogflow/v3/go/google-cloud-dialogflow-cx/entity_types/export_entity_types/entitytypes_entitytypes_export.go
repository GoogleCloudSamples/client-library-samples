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

// [START dialogflow_v3_entitytypes_export_entity_types]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	"cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// Use the ExportEntityTypes method.
func exportEntityTypes(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, entityTypeID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)
	entityTypes := []string{
		fmt.Sprintf("%s/entityTypes/%s", parent, entityTypeID),
	}
	entityTypesContentInline := true

	var clientOpts []option.ClientOption
	if locationID != "global" {
		clientOpts = append(clientOpts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewEntityTypesClient(ctx, clientOpts...)
	if err != nil {
		return fmt.Errorf("creating EntityTypesClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.ExportEntityTypesRequest{
		Parent:      parent,
		EntityTypes: entityTypes,
		Destination: &cxpb.ExportEntityTypesRequest_EntityTypesContentInline{
			EntityTypesContentInline: entityTypesContentInline,
		},
	}

	op, err := client.ExportEntityTypes(ctx, req)
	if err != nil {
		return fmt.Errorf("exporting entity type %q in agent %q (project %q, location %q): %w", entityTypeID, agentID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for export entity types operation for entity type %q in agent %q (project %q, location %q): %w", entityTypeID, agentID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Exported entity types inline content size: %d bytes\n", len(resp.GetEntityTypesContent().GetContent()))

	return nil
}

// [END dialogflow_v3_entitytypes_export_entity_types]