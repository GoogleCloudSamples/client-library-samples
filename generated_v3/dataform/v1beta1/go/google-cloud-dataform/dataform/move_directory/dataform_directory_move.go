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

// [START dataform_v1beta1_dataform_move_directory]

import (
	"context"
	"fmt"
	"io"

	dataform "cloud.google.com/go/dataform/apiv1beta1"
	dataformpb "cloud.google.com/go/dataform/apiv1beta1/dataformpb"
)

// moveDirectory moves a directory from a source path to a destination path in a Dataform workspace.
func moveDirectory(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, workspaceID string, path string, newPath string) error {
	workspace := fmt.Sprintf("projects/%s/locations/%s/repositories/%s/workspaces/%s", projectID, locationID, repositoryID, workspaceID)

	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("dataform.NewClient: %w", err)
	}
	defer client.Close()

	req := &dataformpb.MoveDirectoryRequest{
		Workspace: workspace,
		Path:      path,
		NewPath:   newPath,
	}

	if _, err := client.MoveDirectory(ctx, req); err != nil {
		return fmt.Errorf("failed to move directory: %w", err)
	}

	fmt.Fprintf(w, "Moved directory %s to %s in workspace %s\n", path, newPath, workspace)
	return nil
}

// [END dataform_v1beta1_dataform_move_directory]