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

// [START infra-manager_v1_config_deploymentgrouprevisions_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	config "cloud.google.com/go/config/apiv1"
	"cloud.google.com/go/config/apiv1/configpb"
	"google.golang.org/api/iterator"
)

// listDeploymentGroupRevisions lists revisions of a deployment group in Infrastructure Manager.
func listDeploymentGroupRevisions(ctx context.Context, w io.Writer, projectID string, locationID string, deploymentGroupID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/deploymentGroups/%s", projectID, locationID, deploymentGroupID)

	client, err := config.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating config client: %w", err)
	}
	defer client.Close()

	req := &configpb.ListDeploymentGroupRevisionsRequest{
		Parent: parent,
	}

	it := client.ListDeploymentGroupRevisions(ctx, req)
	var count int
	for {
		resp, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("listing deployment group revisions for deployment group %q in location %q of project %q: %w", deploymentGroupID, locationID, projectID, err)
		}

		fmt.Fprintf(w, "Deployment group revision: %s\n", resp.GetName())
		count++
	}

	if count == 0 {
		fmt.Fprintf(w, "No deployment group revisions found for %s\n", deploymentGroupID)
	}

	return nil
}

// [END infra-manager_v1_config_deploymentgrouprevisions_list]