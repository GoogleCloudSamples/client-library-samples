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

// [START cloudkms_v1_autokey_keyhandle_get]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/kms/apiv1"
	"cloud.google.com/go/kms/apiv1/kmspb"
)

// getKeyHandle retrieves a KeyHandle from Cloud KMS Autokey.
func getKeyHandle(ctx context.Context, w io.Writer, projectID string, locationID string, keyHandleID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/keyHandles/%s", projectID, locationID, keyHandleID)

	client, err := kms.NewAutokeyClient(ctx)
	if err != nil {
		return fmt.Errorf("creating AutokeyClient: %w", err)
	}
	defer client.Close()

	req := &kmspb.GetKeyHandleRequest{
		Name: name,
	}

	keyHandle, err := client.GetKeyHandle(ctx, req)
	if err != nil {
		return fmt.Errorf("getting key handle %q in project %q, location %q: %w", keyHandleID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Retrieved key handle: %s\n", keyHandle.GetName())
	return nil
}

// [END cloudkms_v1_autokey_keyhandle_get]