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

// [START vmmigration_v1_vmmigration_imageimport_get]

import (
	"context"
	"fmt"
	"io"

	vmmigration "cloud.google.com/go/vmmigration/apiv1"
	"cloud.google.com/go/vmmigration/apiv1/vmmigrationpb"
)

// getImageImport retrieves an image import resource from VM Migration.
func getImageImport(ctx context.Context, w io.Writer, projectID string, locationID string, imageImportID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/imageImports/%s", projectID, locationID, imageImportID)

	client, err := vmmigration.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating vmmigration client: %w", err)
	}
	defer client.Close()

	req := &vmmigrationpb.GetImageImportRequest{
		Name: name,
	}

	resp, err := client.GetImageImport(ctx, req)
	if err != nil {
		return fmt.Errorf("getting image import %q in project %q and location %q: %w", imageImportID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved image import: %s\n", resp.GetName())

	return nil
}

// [END vmmigration_v1_vmmigration_imageimport_get]