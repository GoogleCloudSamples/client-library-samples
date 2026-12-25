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

// [START apikeys_v2_apikeys_key_update]

import (
	"context"
	"fmt"
	"io"

	apikeys "cloud.google.com/go/apikeys/apiv2"
	apikeyspb "cloud.google.com/go/apikeys/apiv2/apikeyspb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateKey updates the display name of an existing API key.
func updateKey(ctx context.Context, w io.Writer, projectID string, locationID string, keyID string) error {
	key := &apikeyspb.Key{
		Name:        fmt.Sprintf("projects/%s/locations/%s/keys/%s", projectID, locationID, keyID),
		DisplayName: "Updated Sample Key",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"display_name"},
	}

	client, err := apikeys.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating apikeys client: %w", err)
	}
	defer client.Close()

	req := &apikeyspb.UpdateKeyRequest{
		Key:        key,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateKey(ctx, req)
	if err != nil {
		return fmt.Errorf("updating key %q in location %q of project %q: %w", keyID, locationID, projectID, err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for key update %q in location %q of project %q: %w", keyID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Updated key: %s\n", resp.GetName())

	return nil
}

// [END apikeys_v2_apikeys_key_update]