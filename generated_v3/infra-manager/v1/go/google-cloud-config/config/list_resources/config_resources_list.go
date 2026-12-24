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

// [START infra-manager_v1_config_resources_list]

import (
	"context"
	"fmt"
	"io"

	config "cloud.google.com/go/config/apiv1"
	"cloud.google.com/go/config/apiv1/configpb"
	"google.golang.org/api/iterator"
)

// listResources lists the resources in a deployment revision.
func listResources(ctx context.Context, w io.Writer, projectID string, locationID string, deploymentID string, revisionID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/deployments/%s/revisions/%s", projectID, locationID, deploymentID, revisionID)

	client, err := config.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &configpb.ListResourcesRequest{
		Parent: parent,
	}

	it := client.ListResources(ctx, req)
	for {
		resource, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListResources failed: %w", err)
		}
		fmt.Fprintf(w, "Resource: %s (State: %s)\n", resource.GetName(), resource.GetState())
	}

	return nil
}

// [END infra-manager_v1_config_resources_list]