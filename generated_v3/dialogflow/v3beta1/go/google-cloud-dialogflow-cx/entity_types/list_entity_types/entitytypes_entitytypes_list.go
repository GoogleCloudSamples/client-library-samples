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

// [START dialogflow_v3beta1_entitytypes_entitytypes_list]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	"cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listEntityTypes lists all entity types for the specified Dialogflow CX agent.
func listEntityTypes(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s", projectID, locationID, agentID)

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewEntityTypesClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating EntityTypesClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.ListEntityTypesRequest{
		Parent: parent,
	}

	it := client.ListEntityTypes(ctx, req)
	for {
		entityType, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing entity types for agent %q in project %q, location %q: %w", agentID, projectID, locationID, err)
		}

		fmt.Fprintf(w, "Entity type: %s (Display Name: %s)\n", entityType.GetName(), entityType.GetDisplayName())
	}

	return nil
}

// [END dialogflow_v3beta1_entitytypes_entitytypes_list]