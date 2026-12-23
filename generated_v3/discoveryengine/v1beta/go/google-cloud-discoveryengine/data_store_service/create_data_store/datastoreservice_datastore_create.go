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

// [START discoveryengine_v1beta_datastoreservice_datastore_create]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/api/option"
)

// createDataStore creates a data store in Vertex AI Search.
func createDataStore(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataStoreID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s", projectID, locationID, collectionID)
	dataStore := &discoveryenginepb.DataStore{
		DisplayName:      "Sample Data Store",
		IndustryVertical: discoveryenginepb.IndustryVertical_GENERIC,
		SolutionTypes: []discoveryenginepb.SolutionType{
			discoveryenginepb.SolutionType_SOLUTION_TYPE_SEARCH,
		},
		ContentConfig: discoveryenginepb.DataStore_CONTENT_REQUIRED,
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-discoveryengine.googleapis.com:443", locationID)))
	}

	client, err := discoveryengine.NewDataStoreClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewDataStoreClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.CreateDataStoreRequest{
		Parent:      parent,
		DataStore:   dataStore,
		DataStoreId: dataStoreID,
	}

	op, err := client.CreateDataStore(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateDataStore failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created data store: %s\n", resp.GetName())
	return nil
}

// [END discoveryengine_v1beta_datastoreservice_datastore_create]
