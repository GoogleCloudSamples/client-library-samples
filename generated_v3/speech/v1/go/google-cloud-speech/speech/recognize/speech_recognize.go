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

// [START speech_v1_speech_recognize]

import (
	"context"
	"fmt"
	"io"

	speech "cloud.google.com/go/speech/apiv1"
	speechpb "cloud.google.com/go/speech/apiv1/speechpb"
)

// recognize transcribes audio data using the Cloud Speech Recognize method.
func recognize(ctx context.Context, w io.Writer) error {
	config := &speechpb.RecognitionConfig{
		Encoding:        speechpb.RecognitionConfig_LINEAR16,
		SampleRateHertz: 16000,
		LanguageCode:    "en-US",
	}
	audio := &speechpb.RecognitionAudio{
		AudioSource: &speechpb.RecognitionAudio_Content{
			// Raw 16-bit 16 kHz mono PCM audio samples (1 second of silence).
			Content: make([]byte, 32000),
		},
	}

	client, err := speech.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating speech client: %w", err)
	}
	defer client.Close()

	req := &speechpb.RecognizeRequest{
		Config: config,
		Audio:  audio,
	}

	resp, err := client.Recognize(ctx, req)
	if err != nil {
		return fmt.Errorf("recognizing speech: %w", err)
	}

	if len(resp.GetResults()) == 0 {
		fmt.Fprintln(w, "No transcription results received.")
		return nil
	}

	for _, result := range resp.GetResults() {
		for _, alt := range result.GetAlternatives() {
			fmt.Fprintf(w, "Transcript: %s\n", alt.GetTranscript())
			fmt.Fprintf(w, "Confidence: %f\n", alt.GetConfidence())
		}
	}

	return nil
}

// [END speech_v1_speech_recognize]