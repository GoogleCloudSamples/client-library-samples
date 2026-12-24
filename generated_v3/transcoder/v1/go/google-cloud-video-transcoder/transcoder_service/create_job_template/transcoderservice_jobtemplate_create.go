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

// [START transcoder_v1_transcoderservice_jobtemplate_create]

import (
	"context"
	"fmt"
	"io"

	transcoder "cloud.google.com/go/video/transcoder/apiv1"
	"cloud.google.com/go/video/transcoder/apiv1/transcoderpb"
)

// createJobTemplate creates a reusable template for transcoding jobs.
func createJobTemplate(ctx context.Context, w io.Writer, projectID string, locationID string, jobTemplateID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	videoStream := &transcoderpb.VideoStream{
		CodecSettings: &transcoderpb.VideoStream_H264{
			H264: &transcoderpb.VideoStream_H264CodecSettings{
				BitrateBps: 1000000,
				FrameRate:  30,
			},
		},
	}

	elementaryStream := &transcoderpb.ElementaryStream{
		Key: "video-stream0",
		ElementaryStream: &transcoderpb.ElementaryStream_VideoStream{
			VideoStream: videoStream,
		},
	}

	muxStream := &transcoderpb.MuxStream{
		Key:               "sd",
		Container:         "mp4",
		ElementaryStreams: []string{"video-stream0"},
	}

	jobTemplate := &transcoderpb.JobTemplate{
		Config: &transcoderpb.JobConfig{
			ElementaryStreams: []*transcoderpb.ElementaryStream{elementaryStream},
			MuxStreams:        []*transcoderpb.MuxStream{muxStream},
		},
	}

	client, err := transcoder.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating transcoder client: %w", err)
	}
	defer client.Close()

	req := &transcoderpb.CreateJobTemplateRequest{
		Parent:        parent,
		JobTemplate:   jobTemplate,
		JobTemplateId: jobTemplateID,
	}

	resp, err := client.CreateJobTemplate(ctx, req)
	if err != nil {
		return fmt.Errorf("creating job template %q in project %q, location %q: %w", jobTemplateID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created job template: %s\n", resp.GetName())
	return nil
}

// [END transcoder_v1_transcoderservice_jobtemplate_create]