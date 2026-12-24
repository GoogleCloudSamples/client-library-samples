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

// [START dialogflow_v3_versions_versions_list]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/iterator"
	"google.golang.org/api/option"
)

// listVersions lists versions of the specified flow.
func listVersions(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, flowID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/agents/%s/flows/%s", projectID, locationID, agentID, flowID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewVersionsClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating VersionsClient for project %q in location %q: %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &cxpb.ListVersionsRequest{
		Parent: parent,
	}

	it := client.ListVersions(ctx, req)
	for {
		version, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing versions for flow %q in agent %q (project: %q, location: %q): %w", flowID, agentID, projectID, locationID, err)
		}
		fmt.Fprintf(w, "Version: %s (%s)\n", version.GetName(), version.GetDisplayName())
	}

	return nil
}

// [END dialogflow_v3_versions_versions_list]