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

// [START cloudbuild_v2_cloudbuild_buildtriggers_list]

import (
	"context"
	"fmt"
	"io"

	cloudbuild "cloud.google.com/go/cloudbuild/apiv1/v2"
	cloudbuildpb "cloud.google.com/go/cloudbuild/apiv1/v2/cloudbuildpb"
	"google.golang.org/api/iterator"
)

// listBuildTriggers lists Cloud Build triggers in the specified project.
func listBuildTriggers(ctx context.Context, w io.Writer, projectID string) error {
	client, err := cloudbuild.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating cloudbuild client: %w", err)
	}
	defer client.Close()

	parent := fmt.Sprintf("projects/%s/locations/global", projectID)
	req := &cloudbuildpb.ListBuildTriggersRequest{
		Parent:    parent,
		ProjectId: projectID,
	}

	it := client.ListBuildTriggers(ctx, req)
	for {
		trigger, err := it.Next()
		if err == iterator.Done {
			break
		}
		if err != nil {
			return fmt.Errorf("listing build triggers in project %q: %w", projectID, err)
		}
		fmt.Fprintf(w, "Trigger ID: %s, Name: %s\n", trigger.GetId(), trigger.GetName())
	}

	return nil
}

// [END cloudbuild_v2_cloudbuild_buildtriggers_list]