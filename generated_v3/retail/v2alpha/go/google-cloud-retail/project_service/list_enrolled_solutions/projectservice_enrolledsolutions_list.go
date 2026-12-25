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

// [START retail_v2alpha_projectservice_enrolledsolutions_list]

import (
	"context"
	"fmt"
	"io"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// listEnrolledSolutions retrieves enrolled retail solutions for a project.
func listEnrolledSolutions(ctx context.Context, w io.Writer, projectID string) error {
	parent := fmt.Sprintf("projects/%s", projectID)

	client, err := retail.NewProjectClient(ctx)
	if err != nil {
		return fmt.Errorf("creating project client in project %q: %w", projectID, err)
	}
	defer client.Close()

	req := &retailpb.ListEnrolledSolutionsRequest{
		Parent: parent,
	}

	resp, err := client.ListEnrolledSolutions(ctx, req)
	if err != nil {
		return fmt.Errorf("listing enrolled solutions in project %q: %w", projectID, err)
	}

	for _, solution := range resp.GetEnrolledSolutions() {
		fmt.Fprintf(w, "Enrolled solution: %v\n", solution)
	}

	return nil
}

// [END retail_v2alpha_projectservice_enrolledsolutions_list]