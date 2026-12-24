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

// [START speech_v2_speech_recognizer_delete]

import (
	"context"
	"fmt"
	"io"

	speech "cloud.google.com/go/speech/apiv2"
	"cloud.google.com/go/speech/apiv2/speechpb"
	"google.golang.org/api/option"
)

// deleteRecognizer deletes an existing recognizer using the DeleteRecognizer method.
func deleteRecognizer(ctx context.Context, w io.Writer, projectID string, locationID string, recognizerID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/recognizers/%s", projectID, locationID, recognizerID)

	var opts []option.ClientOption
	if locationID != "" && locationID != "global" {
		opts = append(opts, option.WithEndpoint(fmt.Sprintf("%s-speech.googleapis.com:443", locationID)))
	}

	client, err := speech.NewClient(ctx, opts...)
	if err != nil {
		return fmt.Errorf("creating speech client: %w", err)
	}
	defer client.Close()

	req := &speechpb.DeleteRecognizerRequest{
		Name: name,
	}

	op, err := client.DeleteRecognizer(ctx, req)
	if err != nil {
		return fmt.Errorf("deleting recognizer %q in project %q, location %q: %w", recognizerID, projectID, locationID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for deletion of recognizer %q in project %q, location %q: %w", recognizerID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Deleted recognizer: %s\n", resp.GetName())

	return nil
}

// [END speech_v2_speech_recognizer_delete]