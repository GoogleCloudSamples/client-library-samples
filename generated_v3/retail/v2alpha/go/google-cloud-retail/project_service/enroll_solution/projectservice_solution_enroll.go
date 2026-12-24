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

// [START retail_v2alpha_projectservice_enroll_solution]

import (
	"context"
	"fmt"
	"io"
	"strings"

	retail "cloud.google.com/go/retail/apiv2alpha"
	retailpb "cloud.google.com/go/retail/apiv2alpha/retailpb"
)

// enrollSolution enrolls a retail solution such as search into the specified project.
func enrollSolution(ctx context.Context, w io.Writer, projectID string) error {
	project := fmt.Sprintf("projects/%s", projectID)
	solution := retailpb.SolutionType_SOLUTION_TYPE_SEARCH

	client, err := retail.NewProjectClient(ctx)
	if err != nil {
		return fmt.Errorf("creating retail project client: %w", err)
	}
	defer client.Close()

	req := &retailpb.EnrollSolutionRequest{
		Project:  project,
		Solution: solution,
	}

	op, err := client.EnrollSolution(ctx, req)
	if err != nil {
		return fmt.Errorf("enrolling solution %v in project %q: %w", solution, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		// When the operation finishes without a response payload, the SDK returns
		// an unsupported result type error. Verify completion before returning.
		if !op.Done() || !strings.Contains(err.Error(), "unsupported result type") {
			return fmt.Errorf("waiting for solution enrollment in project %q: %w", projectID, err)
		}
	}

	if resp != nil {
		fmt.Fprintf(w, "Enrolled solution in project %s: %v\n", projectID, resp)
	} else {
		fmt.Fprintf(w, "Enrolled solution in project %s\n", projectID)
	}

	return nil
}

// [END retail_v2alpha_projectservice_enroll_solution]