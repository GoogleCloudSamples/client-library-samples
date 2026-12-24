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

// [START speech_v1p1beta1_adaptation_phraseset_delete]

import (
	"context"
	"fmt"
	"io"

	speech "cloud.google.com/go/speech/apiv1p1beta1"
	speechpb "cloud.google.com/go/speech/apiv1p1beta1/speechpb"
)

// deletePhraseSet deletes an existing PhraseSet resource.
func deletePhraseSet(ctx context.Context, w io.Writer, projectID string, locationID string, phraseSetID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/phraseSets/%s", projectID, locationID, phraseSetID)

	client, err := speech.NewAdaptationClient(ctx)
	if err != nil {
		return fmt.Errorf("NewAdaptationClient failed: %w", err)
	}
	defer client.Close()

	req := &speechpb.DeletePhraseSetRequest{
		Name: name,
	}

	if err := client.DeletePhraseSet(ctx, req); err != nil {
		return fmt.Errorf("DeletePhraseSet: %w", err)
	}

	fmt.Fprintf(w, "Deleted phrase set: %s\n", name)

	return nil
}

// [END speech_v1p1beta1_adaptation_phraseset_delete]