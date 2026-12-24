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

// [START discoveryengine_v1alpha_datastoreservice_datastore_create]

import (
	"context"
	"fmt"
	"io"
	"time"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1alpha"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1alpha/discoveryenginepb"
	"google.golang.org/api/option"
)

// createDataStore creates a data store in the specified collection.
func createDataStore(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataStoreID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/collections/%s", projectID, locationID, collectionID)
	dataStore := &discoveryenginepb.DataStore{
		DisplayName:      "Example Data Store",
		IndustryVertical: discoveryenginepb.IndustryVertical_GENERIC,
		ContentConfig:    discoveryenginepb.DataStore_NO_CONTENT,
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-discoveryengine.googleapis.com:443", locationID)))
	}

	client, err := discoveryengine.NewDataStoreClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("error: NewDataStoreClient failed (project=%s, location=%s): %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &discoveryenginepb.CreateDataStoreRequest{
		Parent:      parent,
		DataStore:   dataStore,
		DataStoreId: dataStoreID,
	}

	op, err := client.CreateDataStore(ctx, req)
	if err != nil {
		return fmt.Errorf("error: CreateDataStore failed (project=%s, location=%s, collection=%s, data_store=%s): %w", projectID, locationID, collectionID, dataStoreID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("error: CreateDataStore wait failed (project=%s, location=%s, collection=%s, data_store=%s): %w", projectID, locationID, collectionID, dataStoreID, err)
	}

	fmt.Fprintf(w, "Created data store: %s\n", resp.GetName())
	fmt.Fprintf(w, "Content Config: %s\n", resp.GetContentConfig())
	if resp.GetCreateTime() != nil {
		fmt.Fprintf(w, "Creation Date: %s\n", resp.GetCreateTime().AsTime().Format(time.RFC3339))
	}
	fmt.Fprintf(w, "Display Name: %s\n", resp.GetDisplayName())
	fmt.Fprintf(w, "Industry Vertical: %s\n", resp.GetIndustryVertical())
	return nil
}

// [END discoveryengine_v1alpha_datastoreservice_datastore_create]
