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

// [START generativelanguage_v1alpha_fileservice_file_create]

import (
	"context"
	"fmt"
	"io"

	generativelanguage "cloud.google.com/go/ai/generativelanguage/apiv1alpha"
	generativelanguagepb "cloud.google.com/go/ai/generativelanguage/apiv1alpha/generativelanguagepb"
)

// createFile creates a file resource using the FileService.
func createFile(ctx context.Context, w io.Writer) error {
	file := &generativelanguagepb.File{
		DisplayName: "Sample File",
	}

	client, err := generativelanguage.NewFileClient(ctx)
	if err != nil {
		return fmt.Errorf("creating file client: %w", err)
	}
	defer client.Close()

	req := &generativelanguagepb.CreateFileRequest{
		File: file,
	}

	resp, err := client.CreateFile(ctx, req)
	if err != nil {
		return fmt.Errorf("creating file: %w", err)
	}

	fmt.Fprintf(w, "Created file: %s\n", resp.GetFile().GetName())
	return nil
}

// [END generativelanguage_v1alpha_fileservice_file_create]