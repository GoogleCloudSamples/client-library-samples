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

// [START discoveryengine_v1alpha_schemaservice_schema_create]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	"cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
)

// createSchema creates a schema for a data store using the SchemaService.
func createSchema(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, schemaID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s", projectID, locationID, dataStoreID)
	schema := &discoveryenginepb.Schema{
		Schema: &discoveryenginepb.Schema_JsonSchema{
			JsonSchema: `{
				"$schema": "https://json-schema.org/draft/2020-12/schema",
				"type": "object",
				"properties": {
					"title": {
						"type": "string"
					}
				}
			}`,
		},
	}

	client, err := discoveryengine.NewSchemaClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSchemaClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.CreateSchemaRequest{
		Parent:   parent,
		Schema:   schema,
		SchemaId: schemaID,
	}

	op, err := client.CreateSchema(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateSchema failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created schema: %s\n", resp.GetName())

	return nil
}

// [END discoveryengine_v1alpha_schemaservice_schema_create]