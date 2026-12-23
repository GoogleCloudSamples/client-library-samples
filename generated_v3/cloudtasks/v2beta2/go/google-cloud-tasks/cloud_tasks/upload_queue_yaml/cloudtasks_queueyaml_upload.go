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

// [START cloudtasks_v2beta2_cloudtasks_upload_queue_yaml]

import (
	"context"
	"fmt"
	"io"

	cloudtasks "cloud.google.com/go/cloudtasks/apiv2beta2"
	cloudtaskspb "cloud.google.com/go/cloudtasks/apiv2beta2/cloudtaskspb"
	httpbody "google.golang.org/genproto/googleapis/api/httpbody"
)

// uploadQueueYaml uploads a queue.yaml configuration to Cloud Tasks.
func uploadQueueYaml(ctx context.Context, w io.Writer, projectID string) error {
	httpBody := &httpbody.HttpBody{
		ContentType: "application/x-yaml",
		Data:        []byte("queue:\n- name: default\n  rate: 5/s\n"),
	}

	client, err := cloudtasks.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Client: %w", err)
	}
	defer client.Close()

	req := &cloudtaskspb.UploadQueueYamlRequest{
		AppId:    projectID,
		HttpBody: httpBody,
	}

	if err := client.UploadQueueYaml(ctx, req); err != nil {
		return fmt.Errorf("uploading queue yaml in project %q: %w", projectID, err)
	}

	fmt.Fprintf(w, "Uploaded queue YAML configuration for project %s\n", projectID)
	return nil
}

// [END cloudtasks_v2beta2_cloudtasks_upload_queue_yaml]