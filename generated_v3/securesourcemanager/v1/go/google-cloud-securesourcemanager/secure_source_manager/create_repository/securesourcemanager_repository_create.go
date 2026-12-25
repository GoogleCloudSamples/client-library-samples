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

// [START securesourcemanager_v1_securesourcemanager_repository_create]

import (
	"context"
	"fmt"
	"io"

	securesourcemanager "cloud.google.com/go/securesourcemanager/apiv1"
	securesourcemanagerpb "cloud.google.com/go/securesourcemanager/apiv1/securesourcemanagerpb"
)

// createRepository creates a repository in a Secure Source Manager instance.
func createRepository(ctx context.Context, w io.Writer, locationID string, repositoryID string, instanceID string, projectID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	repository := &securesourcemanagerpb.Repository{
		Description: "Example repository description",
		Instance:    fmt.Sprintf("projects/%s/locations/%s/instances/%s", projectID, locationID, instanceID),
	}

	client, err := securesourcemanager.NewRESTClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &securesourcemanagerpb.CreateRepositoryRequest{
		Parent:       parent,
		Repository:   repository,
		RepositoryId: repositoryID,
	}

	op, err := client.CreateRepository(ctx, req)
	if err != nil {
		return fmt.Errorf("CreateRepository failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("Wait failed: %w", err)
	}

	fmt.Fprintf(w, "Created repository: %s\n", resp.GetName())
	return nil
}

// [END securesourcemanager_v1_securesourcemanager_repository_create]
