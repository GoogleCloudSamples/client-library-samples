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

// [START dialogflow_v3beta1_transitionroutegroups_transitionroutegroup_delete]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3beta1"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3beta1/cxpb"
	"google.golang.org/api/option"
)

// deleteTransitionRouteGroup deletes a transition route group in the specified flow.
func deleteTransitionRouteGroup(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, flowID string, transitionRouteGroupID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/flows/%s/transitionRouteGroups/%s", projectID, locationID, agentID, flowID, transitionRouteGroupID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewTransitionRouteGroupsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating TransitionRouteGroupsClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.DeleteTransitionRouteGroupRequest{
		Name: name,
	}

	if err := client.DeleteTransitionRouteGroup(ctx, req); err != nil {
		return fmt.Errorf("deleting transition route group %q in project %q (location %q): %w", transitionRouteGroupID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted transition route group: %s\n", name)

	return nil
}

// [END dialogflow_v3beta1_transitionroutegroups_transitionroutegroup_delete]