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

// [START ces_v1beta_agentservice_example_update]

import (
	"context"
	"fmt"
	"io"

	ces "cloud.google.com/go/ces/apiv1beta"
	cespb "cloud.google.com/go/ces/apiv1beta/cespb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateExample updates an existing example in an app.
func updateExample(ctx context.Context, w io.Writer, projectID string, locationID string, appID string, exampleID string) error {
	example := &cespb.Example{
		Name:        fmt.Sprintf("projects/%s/locations/%s/apps/%s/examples/%s", projectID, locationID, appID, exampleID),
		Description: "Updated example description",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := ces.NewAgentClient(ctx)
	if err != nil {
		return fmt.Errorf("creating agent client: %w", err)
	}
	defer client.Close()

	req := &cespb.UpdateExampleRequest{
		Example:    example,
		UpdateMask: updateMask,
	}

	resp, err := client.UpdateExample(ctx, req)
	if err != nil {
		return fmt.Errorf("updating example %q in project %q, location %q, app %q: %w", exampleID, projectID, locationID, appID, err)
	}

	fmt.Fprintf(w, "Updated example: %s\n", resp.GetName())

	return nil
}

// [END ces_v1beta_agentservice_example_update]