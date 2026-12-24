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

// [START cloudresourcemanager_v3_tagbindings_tagbinding_create]

import (
	"context"
	"fmt"
	"io"

	resourcemanager "cloud.google.com/go/resourcemanager/apiv3"
	resourcemanagerpb "cloud.google.com/go/resourcemanager/apiv3/resourcemanagerpb"
)

// createTagBinding creates a tag binding between a project and a tag value.
func createTagBinding(ctx context.Context, w io.Writer, projectID string, tagValueID string) error {
	client, err := resourcemanager.NewTagBindingsClient(ctx)
	if err != nil {
		return fmt.Errorf("creating tag bindings client: %w", err)
	}
	defer client.Close()

	tagBinding := &resourcemanagerpb.TagBinding{
		Parent:   fmt.Sprintf("//cloudresourcemanager.googleapis.com/projects/%s", projectID),
		TagValue: fmt.Sprintf("tagValues/%s", tagValueID),
	}

	req := &resourcemanagerpb.CreateTagBindingRequest{
		TagBinding: tagBinding,
	}

	op, err := client.CreateTagBinding(ctx, req)
	if err != nil {
		return fmt.Errorf("creating tag binding for tag value %q in project %q: %w", tagValueID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for tag binding creation for tag value %q in project %q: %w", tagValueID, projectID, err)
	}

	fmt.Fprintf(w, "Created tag binding: %s\n", resp.GetName())
	return nil
}

// [END cloudresourcemanager_v3_tagbindings_tagbinding_create]