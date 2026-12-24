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

// [START discoveryengine_v1beta_servingconfigservice_servingconfigs_list]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
	"google.golang.org/api/iterator"
)

// listServingConfigs retrieves all serving configurations for the specified data store.
func listServingConfigs(ctx context.Context, w io.Writer, projectID string, locationID string, dataStoreID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/dataStores/%s", projectID, locationID, dataStoreID)

	client, err := discoveryengine.NewServingConfigClient(ctx)
	if err != nil {
		return fmt.Errorf("NewServingConfigClient failed: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ListServingConfigsRequest{
		Parent: parent,
	}

	count := 0
	it := client.ListServingConfigs(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListServingConfigs failed: %w", err)
		}
		fmt.Fprintf(w, "Serving Config Name: %s\n", resp.GetName())
		fmt.Fprintf(w, "Display Name: %s\n", resp.GetDisplayName())
		count++
	}
	fmt.Fprintf(w, "Total serving configs: %d\n", count)

	return nil
}

// [END discoveryengine_v1beta_servingconfigservice_servingconfigs_list]