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

// [START managedkafka_v1_managedschemaregistry_schemaregistry_create]

import (
	"context"
	"fmt"
	"io"
	"strings"

	schemaregistry "cloud.google.com/go/managedkafka/schemaregistry/apiv1"
	schemaregistrypb "cloud.google.com/go/managedkafka/schemaregistry/apiv1/schemaregistrypb"
)

// createSchemaRegistry creates a Managed Service for Apache Kafka schema registry instance.
func createSchemaRegistry(ctx context.Context, w io.Writer, projectID string, locationID string, schemaRegistryID string) error {
	// Schema registry IDs must only contain letters, numbers, and underscores.
	schemaRegistryID = strings.ReplaceAll(schemaRegistryID, "-", "_")
	schemaRegistry := &schemaregistrypb.SchemaRegistry{}
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := schemaregistry.NewManagedSchemaRegistryClient(ctx)
	if err != nil {
		return fmt.Errorf("creating ManagedSchemaRegistryClient: %w", err)
	}
	defer client.Close()

	req := &schemaregistrypb.CreateSchemaRegistryRequest{
		Parent:           parent,
		SchemaRegistryId: schemaRegistryID,
		SchemaRegistry:   schemaRegistry,
	}

	response, err := client.CreateSchemaRegistry(ctx, req)
	if err != nil {
		return fmt.Errorf("creating schema registry %q in location %q for project %q: %w", schemaRegistryID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Created schema registry: %s\n", response.GetName())
	return nil
}

// [END managedkafka_v1_managedschemaregistry_schemaregistry_create]