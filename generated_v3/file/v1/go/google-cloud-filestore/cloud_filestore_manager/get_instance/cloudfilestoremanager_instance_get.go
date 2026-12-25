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

// [START file_v1_cloudfilestoremanager_instance_get]

import (
	"context"
	"fmt"
	"io"

	filestore "cloud.google.com/go/filestore/apiv1"
	"cloud.google.com/go/filestore/apiv1/filestorepb"
)

// getInstance retrieves details of a specific Filestore instance.
func getInstance(ctx context.Context, w io.Writer, projectID string, locationID string, instanceID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/instances/%s", projectID, locationID, instanceID)

	client, err := filestore.NewCloudFilestoreManagerClient(ctx)
	if err != nil {
		return fmt.Errorf("creating CloudFilestoreManagerClient: %w", err)
	}
	defer client.Close()

	req := &filestorepb.GetInstanceRequest{
		Name: name,
	}

	instance, err := client.GetInstance(ctx, req)
	if err != nil {
		return fmt.Errorf("getting Filestore instance %q in location %q of project %q: %w", instanceID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Retrieved Filestore instance: %s\n", instance.GetName())
	return nil
}

// [END file_v1_cloudfilestoremanager_instance_get]