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

// [START texttospeech_v1_texttospeechlongaudiosynthesize_synthesize_long_audio]

import (
	"context"
	"fmt"
	"io"

	texttospeech "cloud.google.com/go/texttospeech/apiv1"
	"cloud.google.com/go/texttospeech/apiv1/texttospeechpb"
)

// synthesizeLongAudio synthesizes long audio from text and stores it in Cloud Storage.
func synthesizeLongAudio(ctx context.Context, w io.Writer, projectID string, locationID string, gcsOutputURI string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)

	input := &texttospeechpb.SynthesisInput{
		InputSource: &texttospeechpb.SynthesisInput_Text{
			Text: "Hello, world! This is a long audio synthesis test.",
		},
	}

	voice := &texttospeechpb.VoiceSelectionParams{
		LanguageCode: "en-US",
		Name:         "en-US-Journey-D",
	}

	audioConfig := &texttospeechpb.AudioConfig{
		AudioEncoding: texttospeechpb.AudioEncoding_LINEAR16,
	}

	client, err := texttospeech.NewTextToSpeechLongAudioSynthesizeClient(ctx)
	if err != nil {
		return fmt.Errorf("creating TextToSpeechLongAudioSynthesizeClient: %w", err)
	}
	defer client.Close()

	req := &texttospeechpb.SynthesizeLongAudioRequest{
		Parent:       parent,
		Input:        input,
		AudioConfig:  audioConfig,
		OutputGcsUri: gcsOutputURI,
		Voice:        voice,
	}

	op, err := client.SynthesizeLongAudio(ctx, req)
	if err != nil {
		return fmt.Errorf("synthesizing long audio in project %q and location %q: %w", projectID, locationID, err)
	}

	if _, err := op.Wait(ctx); err != nil {
		return fmt.Errorf("waiting for synthesize long audio operation in project %q and location %q: %w", projectID, locationID, err)
	}

	fmt.Fprintf(w, "Synthesized audio saved to %s\n", gcsOutputURI)

	return nil
}

// [END texttospeech_v1_texttospeechlongaudiosynthesize_synthesize_long_audio]