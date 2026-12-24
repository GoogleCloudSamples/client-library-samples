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

// [START dataform_v1beta1_dataform_move_folder]

import (
	"context"
	"fmt"
	"io"

	dataform "cloud.google.com/go/dataform/apiv1beta1"
	"cloud.google.com/go/dataform/apiv1beta1/dataformpb"
)

// moveFolder moves a Dataform folder to a new destination folder.
func moveFolder(ctx context.Context, w io.Writer, projectID string, locationID string, sourceFolderID string, destinationFolderID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/folders/%s", projectID, locationID, sourceFolderID)
	destinationContainingFolder := fmt.Sprintf("projects/%s/locations/%s/folders/%s", projectID, locationID, destinationFolderID)

	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating dataform client: %w", err)
	}
	defer client.Close()

	req := &dataformpb.MoveFolderRequest{
		Name:                        name,
		DestinationContainingFolder: &destinationContainingFolder,
	}

	op, err := client.MoveFolder(ctx, req)
	if err != nil {
		return fmt.Errorf("moving folder %q in location %q of project %q: %w", sourceFolderID, locationID, projectID, err)
	}

	if err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting to move folder %q in location %q of project %q: %w", sourceFolderID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Moved folder %q to destination %q\n", name, destinationContainingFolder)
	return nil
}

// [END dataform_v1beta1_dataform_move_folder]