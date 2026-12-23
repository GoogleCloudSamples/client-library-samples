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

// [START discoveryengine_v1beta_cmekconfigservice_cmekconfigs_list]

import (
	"context"
	"fmt"
	"io"

	discoveryengine "cloud.google.com/go/discoveryengine/apiv1beta"
	discoveryenginepb "cloud.google.com/go/discoveryengine/apiv1beta/discoveryenginepb"
)

// listCmekConfigs lists CMEK configurations for a given project and location.
func listCmekConfigs(ctx context.Context, w io.Writer, projectID string, locationID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	client, err := discoveryengine.NewCmekConfigClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CmekConfigClient: %w", err)
	}
	defer client.Close()

	req := &discoveryenginepb.ListCmekConfigsRequest{
		Parent: parent,
	}

	resp, err := client.ListCmekConfigs(ctx, req)
	if err != nil {
		return fmt.Errorf("listing CMEK configs in location %q and project %q: %w", locationID, projectID, err)
	}

	configs := resp.GetCmekConfigs()
	if len(configs) == 0 {
		fmt.Fprintf(w, "No CMEK configurations found in %s\n", parent)
		return nil
	}

	for _, config := range configs {
		fmt.Fprintf(w, "CMEK config: %s\n", config.GetName())
	}

	return nil
}

// [END discoveryengine_v1beta_cmekconfigservice_cmekconfigs_list]