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

// [START discoveryengine_v1_schemaservice_schema_update]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
)

// updateSchema updates an existing schema in a Discovery Engine data store.
func updateSchema(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string, schemaID string) error {
	schemaName := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s/schemas/%s", projectID, locationID, dataStoreID, schemaID)
	schema := &discoveryenginepb.Schema{
		Name: schemaName,
		Schema: &discoveryenginepb.Schema_JsonSchema{
			JsonSchema: `{"$schema":"https://json-schema.org/draft/2020-12/schema","type":"object"}`,
		},
	}

	client, err := discoveryengine.NewSchemaClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSchemaClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.UpdateSchemaRequest{
		Schema: schema,
	}

	op, err := client.UpdateSchema(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateSchema failed: %w", err)
	}

	// Wait for the long-running operation to complete.
	response, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Updated schema: %s\n", response.GetName())
	return nil
}

// [END discoveryengine_v1_schemaservice_schema_update]