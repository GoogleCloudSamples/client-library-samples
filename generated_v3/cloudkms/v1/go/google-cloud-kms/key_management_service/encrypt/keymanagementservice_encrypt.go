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

// [START cloudkms_v1_keymanagementservice_encrypt]

import (
	"context"
	"fmt"
	"io"

	"cloud.google.com/go/kms/apiv1"
	"cloud.google.com/go/kms/apiv1/kmspb"
)

// Use the Encrypt method.
func encrypt(ctx context.Context, w io.Writer, projectID string, locationID string, keyRingID string, cryptoKeyID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s", projectID, locationID, keyRingID, cryptoKeyID)
	plaintext := []byte("Sample plaintext data")

	client, err := kms.NewKeyManagementClient(ctx)
	if err != nil {
		return fmt.Errorf("creating KeyManagementClient: %w", err)
	}
	defer client.Close()

	req := &kmspb.EncryptRequest{
		Name:      name,
		Plaintext: plaintext,
	}

	resp, err := client.Encrypt(ctx, req)
	if err != nil {
		return fmt.Errorf("encrypting data with key %q in key ring %q, location %q, project %q: %w", cryptoKeyID, keyRingID, locationID, projectID, err)
	}

	fmt.Fprintf(w, "Encrypted ciphertext: %x\n", resp.Ciphertext)

	return nil
}

// [END cloudkms_v1_keymanagementservice_encrypt]