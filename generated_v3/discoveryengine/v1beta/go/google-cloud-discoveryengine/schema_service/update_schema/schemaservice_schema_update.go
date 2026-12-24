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

// [START discoveryengine_v1beta_schemaservice_schema_update]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	"cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
)

// updateSchema demonstrates how to update an existing schema in a data store.
func updateSchema(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, schemaID string) error {
	client, err := discoveryengine.NewSchemaClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSchemaClient failed: %w", err)
	}
	defer client.Close()

	// Retrieve the existing schema before updating. This Get-then-Update flow is an intentional exception
	// to single-target rules because UpdateSchema performs a full replacement and Schema has no etag field.
	schemaName := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/schemas/%s", projectID, locationID, dataStoreID, schemaID)
	_, err = client.GetSchema(ctx, &discoveryenginepb.GetSchemaRequest{
		Name: schemaName,
	})
	if err != nil {
		return fmt.Errorf("GetSchema failed: %w", err)
	}

	schema := &discoveryenginepb.Schema{
		Name: schemaName,
		Schema: &discoveryenginepb.Schema_JsonSchema{
			JsonSchema: `{"$schema":"https://json-schema.org/draft/2020-12/schema","type":"object","properties":{"title":{"type":"string","searchable":true,"retrievable":true},"description":{"type":"string","retrievable":true}}}`,
		},
	}

	req := &discoveryenginepb.UpdateSchemaRequest{
		Schema: schema,
	}

	op, err := client.UpdateSchema(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateSchema failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated schema: %s\n", resp.GetName())

	return nil
}

// [END discoveryengine_v1beta_schemaservice_schema_update]