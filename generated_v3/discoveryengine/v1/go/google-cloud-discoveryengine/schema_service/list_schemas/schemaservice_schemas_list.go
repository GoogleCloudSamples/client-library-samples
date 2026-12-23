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

// [START discoveryengine_v1_schemaservice_schemas_list]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listSchemas retrieves all schemas defined for a given data store.
func listSchemas(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s", projectID, locationID, dataStoreID)

	var opts []option.ClientOption
	if locationID != "global" && locationID != "" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-discoveryengine.googleapis.com:443", locationID)))
	}

	client, err := discoveryengine.NewSchemaClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewSchemaClient failed (project=%s, location=%s): %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &discoveryenginepb.ListSchemasRequest{
		Parent: parent,
	}

	it := client.ListSchemas(ctx, req)
	for {
		schema, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate schemas (parent=%s): %w", parent, err)
		}

		fmt.Fprintf(w, "Schema: %s\n", schema.GetName())
	}

	return nil
}

// [END discoveryengine_v1_schemaservice_schemas_list]