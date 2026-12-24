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

// [START vmmigration_v1_vmmigration_targetproject_delete]

import (
	"context"
	"fmt"
	"io"

	vmmigration "cloud.google.com/go/vmmigration/apiv1"
	vmmigrationpb "cloud.google.com/go/vmmigration/apiv1/vmmigrationpb"
)

// Use the DeleteTargetProject method.
func deleteTargetProject(ctx context.Context, w io.Writer, projectID string, locationID string, targetProjectID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/targetProjects/%s", projectID, locationID, targetProjectID)

	client, err := vmmigration.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating client for target project %q in project %q (location: %q): %w", targetProjectID, projectID, locationID, err)
	}
	defer client.Close()

	req := &vmmigrationpb.DeleteTargetProjectRequest{
		Name: name,
	}

	op, err := client.DeleteTargetProject(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting target project %q in project %q (location: %q): %w", targetProjectID, projectID, locationID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for deletion of target project %q in project %q (location: %q): %w", targetProjectID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted target project: %s\n", targetProjectID)
	return nil
}

// [END vmmigration_v1_vmmigration_targetproject_delete]