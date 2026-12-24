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

// [START generativelanguage_v1alpha_fileservice_file_get]

import (
	"context"
	"fmt"
	"io"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1alpha"
	"cloud.google.com/go/ai/generativelanguage/apiv1alpha/generativelanguagepb"
)

// getFile retrieves metadata for an existing file resource.
func getFile(ctx context.Context, w io.Writer, fileID string) error {
	name := fmt.Sprintf("files/%s", fileID)

	client, err := generativelanguage.NewFileClient(ctx)
	if err != nil {
		return fmt.Errorf("creating FileClient: %w", err)
	}
	defer client.Close()

	req := &generativelanguagepb.GetFileRequest{
		Name: name,
	}

	file, err := client.GetFile(ctx, req)
	if err != nil {
		return fmt.Errorf("getting file %q: %w", fileID, err)
	}

	fmt.Fprintf(w, "Retrieved file: %s (state: %s)\n", file.GetName(), file.GetState())

	return nil
}

// [END generativelanguage_v1alpha_fileservice_file_get]