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

// [START speech_v2_speech_recognize]

import (
	"context"
	"fmt"
	"io"

	speech "cloud.google.com/go/speech/apiv2"
	speechpb "cloud.google.com/go/speech/apiv2/speechpb"
	"google.golang.org/api/option"
)

// recognize transcribes audio content using an existing recognizer.
func recognize(ctx context.Context, w io.Writer, projectID string, locationID string, recognizerID string, content string) error {
	recognizer := fmt.Sprintf("projects/%s/locations/%s/recognizers/%s", projectID, locationID, recognizerID)

	var opts []option.ClientOption
	if locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-speech.googleapis.com:443", locationID)))
	}

	client, err := speech.NewClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &speechpb.RecognizeRequest{
		Recognizer: recognizer,
		Config: &speechpb.RecognitionConfig{
			DecodingConfig: &speechpb.RecognitionConfig_ExplicitDecodingConfig{
				ExplicitDecodingConfig: &speechpb.ExplicitDecodingConfig{
					Encoding:          speechpb.ExplicitDecodingConfig_LINEAR16,
					SampleRateHertz:   16000,
					AudioChannelCount: 1,
				},
			},
		},
		AudioSource: &speechpb.RecognizeRequest_Content{
			Content: []byte(content),
		},
	}

	resp, err := client.Recognize(ctx, req)
	if err != nil {
		return fmt.Errorf("Recognize failed: %w", err)
	}

	fmt.Fprintf(w, "Request ID: %s\n", resp.GetMetadata().GetRequestId())
	fmt.Fprintf(w, "Results Count: %d\n", len(resp.GetResults()))
	for _, result := range resp.GetResults() {
		for _, alternative := range result.GetAlternatives() {
			fmt.Fprintf(w, "Transcription: %s\n", alternative.GetTranscript())
		}
	}

	return nil
}

// [END speech_v2_speech_recognize]