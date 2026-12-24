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

// [START clouderrorreporting_v1beta1_errorstatsservice_groupstats_list]

import (
	"context"
	"fmt"
	"io"

	clouderrorreporting "cloud.google.com/go/errorreporting/apiv1beta1"
	"cloud.google.com/go/errorreporting/apiv1beta1/errorreportingpb"
	"google.golang.org/api/iterator"
)

// listGroupStats lists error group statistics for a Google Cloud project.
func listGroupStats(ctx context.Context, w io.Writer, projectID string) error {
	projectName := fmt.Sprintf("projects/%s", projectID)

	client, err := clouderrorreporting.NewErrorStatsClient(ctx)
	if err != nil {
		return fmt.Errorf("NewErrorStatsClient failed: %w", err)
	}
	defer client.Close()

	req := &errorreportingpb.ListGroupStatsRequest{
		ProjectName: projectName,
	}

	it := client.ListGroupStats(ctx, req)
	for {
		groupStats, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("failed to iterate group stats: %w", err)
		}

		fmt.Fprintf(w, "Group: %s, Count: %d\n", groupStats.GetGroup().GetName(), groupStats.GetCount())
	}

	return nil
}

// [END clouderrorreporting_v1beta1_errorstatsservice_groupstats_list]