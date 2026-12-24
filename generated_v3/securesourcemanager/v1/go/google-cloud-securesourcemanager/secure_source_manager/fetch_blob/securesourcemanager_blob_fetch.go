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

// [START securesourcemanager_v1_securesourcemanager_fetch_blob]

import (
	"context"
	"fmt"
	"io"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	"cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
	"google.golang.org/api/option"
)

// fetchBlob retrieves the content of a Git blob from a Secure Source Manager repository.
func fetchBlob(ctx context.Context, w io.Writer, locationID string, repositoryID string, projectID string, sha string) error {
	repository := fmt.Sprintf("projects/%s/locations/%s/repositories/%s", projectID, locationID, repositoryID)

	endpoint := fmt.Sprintf("securesourcemanager.%s.rep.googleapis.com:443", locationID)
	client, err := securesourcemanager.NewClient(ctx, option.WithEndpoint(endpoint))
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &securesourcemanagerpb.FetchBlobRequest{
		Repository: repository,
		Sha:        sha,
	}

	resp, err := client.FetchBlob(ctx, req)
	if err != nil {
		return fmt.Errorf("FetchBlob failed: %w", err)
	}

	fmt.Fprintf(w, "Fetched blob: %s\n", resp.GetContent())
	return nil
}

// [END securesourcemanager_v1_securesourcemanager_fetch_blob]
