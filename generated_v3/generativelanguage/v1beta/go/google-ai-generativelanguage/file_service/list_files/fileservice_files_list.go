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

// [START generativelanguage_v1beta_fileservice_files_list]

import (
	"context"
	"errors"
	"fmt"
	"io"

	"cloud.google.com/go/ai/generativelanguage/apiv1beta"
	"cloud.google.com/go/ai/generativelanguage/apiv1beta/generativelanguagepb"
	"google.golang.org/api/iterator"
)

// listFiles lists files using FileService.
func listFiles(ctx context.Context, w io.Writer) error {
	client, err := generativelanguage.NewFileClient(ctx)
	if err != nil {
		return fmt.Errorf("creating FileClient: %w", err)
	}
	defer client.Close()

	req := &generativelanguagepb.ListFilesRequest{
		PageSize: 10,
	}

	it := client.ListFiles(ctx, req)
	for {
		file, err := it.Next()
		if errors.Is(err, iterator.Done) {
			break
		}
		if err != nil {
			return fmt.Errorf("iterating files: %w", err)
		}
		fmt.Fprintf(w, "File: %s (display name: %s)\n", file.GetName(), file.GetDisplayName())
	}

	return nil
}

// [END generativelanguage_v1beta_fileservice_files_list]