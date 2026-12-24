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

// [START ces_v1beta_agentservice_changelog_get]

import (
	"context"
	"fmt"
	"io"

	ces "cloud.google.com/go/ces/apiv1beta"
	cespb "cloud.google.com/go/ces/apiv1beta/cespb"
)

// Use the GetChangelog method.
func getChangelog(ctx context.Context, w io.Writer, projectID string, locationID string, appID string, changelogID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/apps/%s/changelogs/%s", projectID, locationID, appID, changelogID)

	client, err := ces.NewAgentClient(ctx)
	if err != nil {
		return fmt.Errorf("creating AgentClient: %w", err)
	}
	defer client.Close()

	req := &cespb.GetChangelogRequest{
		Name: name,
	}

	resp, err := client.GetChangelog(ctx, req)
	if err != nil {
		return fmt.Errorf("getting changelog %q for app %q in project %q (location: %q): %w", changelogID, appID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved changelog: %s\n", resp.GetName())
	return nil
}

// [END ces_v1beta_agentservice_changelog_get]