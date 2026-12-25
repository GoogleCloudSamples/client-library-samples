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

// [START discoveryengine_v1beta_searchtuningservice_custommodels_list]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
)

// listCustomModels lists custom models associated with a data store.
func listCustomModels(ctx context.Context, w io.Writer, projectID string, locationID string, collectionID string, dataStoreID string) error {
	dataStore := fmt.Sprintf("projects/%s/locations/%s/collections/%s/dataStores/%s", projectID, locationID, collectionID, dataStoreID)

	client, err := discoveryengine.NewSearchTuningClient(ctx)
	if err != nil {
		return fmt.Errorf("NewSearchTuningClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ListCustomModelsRequest{
		DataStore: dataStore,
	}

	resp, err := client.ListCustomModels(ctx, req)
	if err != nil {
		return fmt.Errorf("ListCustomModels failed: %w", err)
	}

	models := resp.GetModels()
	fmt.Fprintf(w, "Found %d custom models for data store %s\n", len(models), dataStore)
	for _, model := range models {
		fmt.Fprintf(w, "Model: %s, Version: %d, State: %v\n", model.GetName(), model.GetModelVersion(), model.GetModelState())
	}

	return nil
}

// [END discoveryengine_v1beta_searchtuningservice_custommodels_list]