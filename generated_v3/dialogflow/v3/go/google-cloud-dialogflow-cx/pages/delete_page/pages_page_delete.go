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

// [START dialogflow_v3_pages_page_delete]

import (
	"context"
	"fmt"
	"io"

	cx "cloud.google.com/go/dialogflow/cx/apiv3"
	cxpb "cloud.google.com/go/dialogflow/cx/apiv3/cxpb"
	"google.golang.org/api/option"
)

// deletePage deletes an existing page in a Dialogflow CX flow.
func deletePage(ctx context.Context, w io.Writer, projectID string, locationID string, agentID string, flowID string, pageID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/agents/%s/flows/%s/pages/%s", projectID, locationID, agentID, flowID, pageID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-dialogflow.googleapis.com:443", locationID)))
	}

	client, err := cx.NewPagesClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating PagesClient: %w", err)
	}
	defer client.Close()

	req := &cxpb.DeletePageRequest{
		Name: name,
	}

	if err := client.DeletePage(ctx, req); err != nil {
		return fmt.Errorf("deleting page %q in flow %q, agent %q, location %q, project %q: %w", pageID, flowID, agentID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Deleted page: %s\n", name)

	return nil
}

// [END dialogflow_v3_pages_page_delete]