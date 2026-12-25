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

// [START retail_v2_usereventservice_import_user_events]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2"
	"cloud.google.com/go/retail/apiv2/retailpb"
	"google.golang.org/protobuf/types/known/timestamppb"
)

// Use the ImportUserEvents method.
func importUserEvents(ctx context.Context, w io.Writer, projectID string, locationID string, catalogID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/catalogs/%s", projectID, locationID, catalogID)

	inputConfig := &retailpb.UserEventInputConfig{
		Source: &retailpb.UserEventInputConfig_UserEventInlineSource{
			UserEventInlineSource: &retailpb.UserEventInlineSource{
				UserEvents: []*retailpb.UserEvent{
					{
						EventType: "home-page-view",
						VisitorId: "example-visitor-123",
						EventTime: timestamppb.Now(),
					},
				},
			},
		},
	}

	client, err := retail.NewUserEventClient(ctx)
	if err != nil {
		return fmt.Errorf("creating retail user event client in project %q: %w", projectID, err)
	}
	defer client.Close()

	req := &retailpb.ImportUserEventsRequest{
		Parent:      parent,
		InputConfig: inputConfig,
	}

	op, err := client.ImportUserEvents(ctx, req)
	if err != nil {
		return fmt.Errorf("importing user events into parent %q: %w", parent, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for user event import into parent %q: %w", parent, err)
	}

	fmt.Fprintf(w, "Imported user events into %s. Joined events: %d, Unjoined events: %d\n",
		parent,
		resp.GetImportSummary().GetJoinedEventsCount(),
		resp.GetImportSummary().GetUnjoinedEventsCount(),
	)

	return nil
}

// [END retail_v2_usereventservice_import_user_events]