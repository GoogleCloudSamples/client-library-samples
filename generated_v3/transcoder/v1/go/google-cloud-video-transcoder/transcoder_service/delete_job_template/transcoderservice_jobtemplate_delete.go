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

// [START transcoder_v1_transcoderservice_jobtemplate_delete]

import (
	"context"
	"fmt"
	"io"

	transcoder "cloud.google.com/go/video/transcoder/apiv1"
	"cloud.google.com/go/video/transcoder/apiv1/transcoderpb"
)

// deleteJobTemplate deletes an existing job template.
func deleteJobTemplate(ctx context.Context, w io.Writer, projectID string, locationID string, jobTemplateID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/jobTemplates/%s", projectID, locationID, jobTemplateID)

	client, err := transcoder.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating Client: %w", err)
	}
	defer client.Close()

	req := &transcoderpb.DeleteJobTemplateRequest{
		Name: name,
	}

	if err := client.DeleteJobTemplate(ctx, req); err != nil {
		return fmt.Errorf("deleting job template %q in project %q and location %q: %w", jobTemplateID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted job template: %s\n", name)
	return nil
}

// [END transcoder_v1_transcoderservice_jobtemplate_delete]