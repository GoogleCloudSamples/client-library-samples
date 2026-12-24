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

// [START speech_v2_speech_streaming_recognize]

import (
	"context"
	"errors"
	"fmt"
	"io"

	speech "cloud.google.com/go/speech/apiv2"
	"cloud.google.com/go/speech/apiv2/speechpb"
	"google.golang.org/api/option"
)

// streamingRecognize demonstrates calling the StreamingRecognize method in Cloud Speech-to-Text API v2.
func streamingRecognize(ctx context.Context, w io.Writer, projectID string, locationID string, recognizerID string) error {
	recognizer := fmt.Sprintf("projects/%s/locations/%s/recognizers/%s", projectID, locationID, recognizerID)
	streamingConfig := &speechpb.StreamingRecognitionConfig{
		Config: &speechpb.RecognitionConfig{
			DecodingConfig: &speechpb.RecognitionConfig_ExplicitDecodingConfig{
				ExplicitDecodingConfig: &speechpb.ExplicitDecodingConfig{
					Encoding:          speechpb.ExplicitDecodingConfig_LINEAR16,
					SampleRateHertz:   16000,
					AudioChannelCount: 1,
				},
			},
		},
		StreamingFeatures: &speechpb.StreamingRecognitionFeatures{
			InterimResults: true,
		},
	}

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-speech.googleapis.com:443", locationID)))
	}

	client, err := speech.NewClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating speech client for recognizer %q in project %q and location %q: %w", recognizerID, projectID, locationID, err)
	}
	defer client.Close()

	stream, err := client.StreamingRecognize(ctx)
	if err != nil {
		return fmt.Errorf("opening recognition stream for recognizer %q in project %q and location %q: %w", recognizerID, projectID, locationID, err)
	}

	// Supply the recognizer and streaming config in the first request.
	req := &speechpb.StreamingRecognizeRequest{
		Recognizer: recognizer,
		StreamingRequest: &speechpb.StreamingRecognizeRequest_StreamingConfig{
			StreamingConfig: streamingConfig,
		},
	}
	if err := stream.Send(req); err != nil {
		return fmt.Errorf("sending streaming config for recognizer %q in project %q and location %q: %w", recognizerID, projectID, locationID, err)
	}

	// Close the send direction of the stream to signal that no further audio is transmitted.
	if err := stream.CloseSend(); err != nil {
		return fmt.Errorf("closing send stream for recognizer %q in project %q and location %q: %w", recognizerID, projectID, locationID, err)
	}

	// Read streaming recognition responses until the stream finishes.
	for {
		resp, err := stream.Recv()
		if errors.Is(err, io.EOF) {
			break
		}
		if err != nil {
			return fmt.Errorf("receiving stream response for recognizer %q in project %q and location %q: %w", recognizerID, projectID, locationID, err)
		}
		for _, result := range resp.GetResults() {
			for _, alternative := range result.GetAlternatives() {
				fmt.Fprintf(w, "Transcript: %s\n", alternative.GetTranscript())
			}
		}
	}

	fmt.Fprintf(w, "Streaming recognition completed successfully.\n")
	return nil
}

// [END speech_v2_speech_streaming_recognize]