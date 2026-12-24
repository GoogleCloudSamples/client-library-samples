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

// [START cloudkms_v1_autokey_keyhandle_create]

import (
	"context"
	"fmt"
	"io"

	kms "cloud.google.com/go/kms/apiv1"
	"cloud.google.com/go/kms/apiv1/kmspb"
)

// createKeyHandle creates a new KeyHandle for a resource using Cloud KMS Autokey.
func createKeyHandle(ctx context.Context, w io.Writer, projectID string, locationID string, keyHandleID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	keyHandle := &kmspb.KeyHandle{
		ResourceTypeSelector: "compute.googleapis.com/Disk",
	}

	client, err := kms.NewAutokeyClient(ctx)
	if err != nil {
		return fmt.Errorf("creating autokey client: %w", err)
	}
	defer client.Close()

	req := &kmspb.CreateKeyHandleRequest{
		Parent:      parent,
		KeyHandleId: keyHandleID,
		KeyHandle:   keyHandle,
	}

	op, err := client.CreateKeyHandle(ctx, req)
	if err != nil {
		return fmt.Errorf("creating key handle %q in location %q of project %q: %w", keyHandleID, locationID, projectID, err)
	}

	result, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for key handle %q creation in location %q of project %q: %w", keyHandleID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Created key handle: %s\n", result.GetName())
	return nil
}

// [END cloudkms_v1_autokey_keyhandle_create]