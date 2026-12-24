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

// [START clouderrorreporting_v1beta1_errorstatsservice_events_list]

import (
	"context"
	"fmt"
	"io"

	clouderrorreporting "cloud.google.com/go/errorreporting/apiv1beta1"
	clouderrorreportingpb "cloud.google.com/go/errorreporting/apiv1beta1/errorreportingpb"
	"google.golang.org/api/iterator"
)

// listEvents lists error events for a specified error group.
func listEvents(ctx context.Context, w io.Writer, projectID string, groupID string) error {
	projectName := fmt.Sprintf("projects/%s", projectID)

	client, err := clouderrorreporting.NewErrorStatsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewErrorStatsClient failed: %w", err)
	}
	defer client.Close()

	req := &clouderrorreportingpb.ListEventsRequest{
		ProjectName: projectName,
		GroupId:     groupID,
	}

	it := client.ListEvents(ctx, req)
	for {
		event, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("ListEvents next: %w", err)
		}
		fmt.Fprintf(w, "Received event: %s\n", event.GetMessage())
	}

	return nil
}

// [END clouderrorreporting_v1beta1_errorstatsservice_events_list]