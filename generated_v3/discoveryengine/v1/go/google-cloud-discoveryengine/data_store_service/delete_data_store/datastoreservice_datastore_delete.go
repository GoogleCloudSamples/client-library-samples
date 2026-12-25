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

// [START discoveryengine_v1_datastoreservice_datastore_delete]

import (
	"context"
	"fmt"
	"io"
	"strings"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1/discoveryenginepb"
)

// deleteDataStore deletes an existing DataStore.
func deleteDataStore(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s", projectID, locationID, dataStoreID)

	client, err := discoveryengine.NewDataStoreClient(ctx)
	if err != nil {
		return fmt.Errorf("NewDataStoreClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.DeleteDataStoreRequest{
		Name: name,
	}

	op, err := client.DeleteDataStore(ctx, req)
	if err != nil {
		return fmt.Errorf("DeleteDataStore: %w", err)
	}

	// Discovery Engine DeleteDataStore LRO may complete with an empty (nil) result.
	if err := op.Wait(ctx); err != nil && !strings.Contains(err.Error(), "unsupported result type <nil>") {
		return fmt.Errorf("Wait: %w", err)
	}

	fmt.Fprintf(w, "Deleted DataStore: %s\n", name)

	return nil
}

// [END discoveryengine_v1_datastoreservice_datastore_delete]