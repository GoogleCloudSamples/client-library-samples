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

// [START infra-manager_v1_config_deploymentgroup_get]

import (
	"context"
	"fmt"
	"io"

	config "cloud.google.com/go/config/apiv1"
	configpb "cloud.google.com/go/config/apiv1/configpb"
)

// getDeploymentGroup gets details of an existing deployment group.
func getDeploymentGroup(ctx context.Context, w io.Writer, projectID string, locationID string, deploymentGroupID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/deploymentGroups/%s", projectID, locationID, deploymentGroupID)

	client, err := config.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating config client: %w", err)
	}
	defer client.Close()

	req := &configpb.GetDeploymentGroupRequest{
		Name: name,
	}

	deploymentGroup, err := client.GetDeploymentGroup(ctx, req)
	if err != nil {
		return fmt.Errorf("getting deployment group %q in location %q in project %q: %w", deploymentGroupID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved deployment group: %s\n", deploymentGroup.GetName())
	return nil
}

// [END infra-manager_v1_config_deploymentgroup_get]