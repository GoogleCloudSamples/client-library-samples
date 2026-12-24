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

// [START dataform_v1_dataform_read_repository_file]

import (
	"context"
	"fmt"
	"io"

	dataform "cloud.google.com/go/dataform/apiv1"
	dataformpb "cloud.google.com/go/dataform/apiv1/dataformpb"
)

// readRepositoryFile reads the contents of a file from a Dataform repository.
func readRepositoryFile(ctx context.Context, w io.Writer, projectID string, locationID string, repositoryID string, path string) error {
	client, err := dataform.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("dataform.NewClient: %w", err)
	}
	defer client.Close()

	name := fmt.Sprintf("projects/%s/locations/%s/repositories/%s", projectID, locationID, repositoryID)
	req := &dataformpb.ReadRepositoryFileRequest{
		Name: name,
		Path: path,
	}

	resp, err := client.ReadRepositoryFile(ctx, req)
	if err != nil {
		return fmt.Errorf("ReadRepositoryFile: %w", err)
	}

	fmt.Fprintf(w, "File %s content:\n%s\n", path, string(resp.GetContents()))

	return nil
}

// [END dataform_v1_dataform_read_repository_file]