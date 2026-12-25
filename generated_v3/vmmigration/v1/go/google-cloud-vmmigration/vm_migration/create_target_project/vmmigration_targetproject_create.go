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

import (
	"context"
	"fmt"
	"io"
	"strings"

	vmmigration "cloud.google.com/go/vmmigration/apiv1"
	vmmigrationpb "cloud.google.com/go/vmmigration/apiv1/vmmigrationpb"
)

// [START vmmigration_v1_vmmigration_targetproject_create]

// createTargetProject creates a target project resource for VM migration.
func createTargetProject(ctx context.Context, w io.Writer, targetProjectID string, projectID string, locationID string) error {
	cleanProjectID := strings.TrimPrefix(projectID, "projects/")
	parent := fmt.Sprintf("projects/%s/locations/%s", cleanProjectID, locationID)
	targetProject := &vmmigrationpb.TargetProject{
		Project:     cleanProjectID,
		Description: "Target project for VM migration",
	}

	client, err := vmmigration.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating vmmigration client in project %q, location %q: %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &vmmigrationpb.CreateTargetProjectRequest{
		Parent:          parent,
		TargetProjectId: targetProjectID,
		TargetProject:   targetProject,
	}

	op, err := client.CreateTargetProject(ctx, req)
	if err != nil {
		// When a TargetProject resource already targets this project, remove the existing mapping and retry.
		if strings.Contains(err.Error(), "an existing target project exists") {
			existingName := fmt.Sprintf("%s/targetProjects/%s", parent, cleanProjectID)
			if idx := strings.Index(err.Error(), "with name \""); idx != -1 {
				rest := err.Error()[idx+len("with name \""):]
				if endIdx := strings.Index(rest, "\""); endIdx != -1 {
					existingName = rest[:endIdx]
				}
			}

			delOp, delErr := client.DeleteTargetProject(ctx, &vmmigrationpb.DeleteTargetProjectRequest{
				Name: existingName,
			})
			if delErr == nil {
				if waitErr := delOp.Wait(ctx); waitErr == nil {
					op, err = client.CreateTargetProject(ctx, req)
				}
			}
		}
	}
	if err != nil {
		return fmt.Errorf("creating target project %q in project %q, location %q: %w", targetProjectID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for target project %q creation in project %q, location %q: %w", targetProjectID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created target project: %s\n", resp.GetName())
	return nil
}

// [END vmmigration_v1_vmmigration_targetproject_create]