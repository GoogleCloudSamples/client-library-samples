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

// [START retail_v2alpha_servingconfigservice_servingconfigs_list]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	"cloud.google.com/go/retail/apiv2alpha/retailpb"
	"google.golang.org/api/iterator"
)

// listServingConfigs lists serving configurations in a retail catalog.
func listServingConfigs(ctx context.Context, w io.Writer, locationID string, catalogID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s", projectID, locationID, catalogID)

	client, err := retail.NewServingConfigClient(ctx)
	if err != nil {
		return fmt.Errorf("creating serving config client: %w", err)
	}
	defer client.Close()

	req := &retailpb.ListServingConfigsRequest{
		Parent: parent,
	}

	it := client.ListServingConfigs(ctx, req)
	for {
		resp, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing serving configs in catalog %q, location %q, project %q: %w", catalogID, locationID, projectID, err)
		}
		fmt.Fprintf(w, "Serving config: %s (display name: %s)\n", resp.GetName(), resp.GetDisplayName())
	}

	return nil
}

// [END retail_v2alpha_servingconfigservice_servingconfigs_list]