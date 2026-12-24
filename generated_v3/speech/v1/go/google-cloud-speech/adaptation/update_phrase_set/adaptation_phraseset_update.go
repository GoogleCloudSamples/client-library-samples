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

// [START speech_v1_adaptation_phraseset_update]

import (
	"context"
	"fmt"
	"io"

	speech "cloud.google.com/go/speech/apiv1"
	"cloud.google.com/go/speech/apiv1/speechpb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updatePhraseSet updates the boost value of an existing phrase set.
func updatePhraseSet(ctx context.Context, w io.Writer, projectID string, locationID string, phraseSetID string) error {
	phraseSet := &speechpb.PhraseSet{
		Name:  fmt.Sprintf("projects/%s/locations/%s/phraseSets/%s", projectID, locationID, phraseSetID),
		Boost: 10.0,
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"boost"},
	}

	client, err := speech.NewAdaptationClient(ctx)
	if err != nil {
		return fmt.Errorf("creating AdaptationClient: %w", err)
	}
	defer client.Close()

	req := &speechpb.UpdatePhraseSetRequest{
		PhraseSet:  phraseSet,
		UpdateMask: updateMask,
	}

	response, err := client.UpdatePhraseSet(ctx, req)
	if err != nil {
		return fmt.Errorf("updating phrase set %q in project %q, location %q: %w", phraseSetID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Updated phrase set: %s\n", response.GetName())

	return nil
}

// [END speech_v1_adaptation_phraseset_update]