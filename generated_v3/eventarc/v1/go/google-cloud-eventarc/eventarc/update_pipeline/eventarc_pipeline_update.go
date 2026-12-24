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

// [START eventarc_v1_eventarc_pipeline_update]

import (
	"context"
	"fmt"
	"io"

	eventarc "cloud.google.com/go/eventarc/apiv1"
	"cloud.google.com/go/eventarc/apiv1/eventarcpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updatePipeline updates the display name of an existing Eventarc pipeline.
func updatePipeline(ctx context.Context, w io.Writer, projectID string, locationID string, pipelineID string) error {
	pipeline := &eventarcpb.Pipeline{
		Name:        fmt.Sprintf("projects/%s/locations/%s/pipelines/%s", projectID, locationID, pipelineID),
		DisplayName: "Updated Sample Pipeline",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	client, err := eventarc.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating eventarc client: %w", err)
	}
	defer client.Close()

	req := &eventarcpb.UpdatePipelineRequest{
		Pipeline:   pipeline,
		UpdateMask: updateMask,
	}

	op, err := client.UpdatePipeline(ctx, req)
	if err != nil {
		return fmt.Errorf("updating pipeline %q in location %q in project %q: %w", pipelineID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for pipeline %q update in location %q in project %q: %w", pipelineID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated pipeline: %s\n", resp.GetName())
	return nil
}

// [END eventarc_v1_eventarc_pipeline_update]