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

// [START cloudkms_v1_keymanagementservice_raw_decrypt]

import (
	"context"
	"fmt"
	"io"

	kms "cloud.google.com/go/kms/apiv1"
	"cloud.google.com/go/kms/apiv1/kmspb"
)

// rawDecrypt decrypts ciphertext using a symmetric Cloud KMS key version configured with purpose RAW_ENCRYPT_DECRYPT.
func rawDecrypt(ctx context.Context, w io.Writer, projectID string, locationID string, keyRingID string, cryptoKeyID string, cryptoKeyVersionID string) error {
	name := fmt.Sprintf("projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s/cryptoKeyVersions/%s",
		projectID, locationID, keyRingID, cryptoKeyID, cryptoKeyVersionID)

	client, err := kms.NewKeyManagementClient(ctx)
	if err != nil {
		return fmt.Errorf("creating KeyManagementClient: %w", err)
	}
	defer client.Close()

	// Plaintext is encrypted first to obtain valid ciphertext and a matching initialization vector.
	encryptReq := &kmspb.RawEncryptRequest{
		Name:      name,
		Plaintext: []byte("example-plaintext"),
	}
	encryptResp, err := client.RawEncrypt(ctx, encryptReq)
	if err != nil {
		return fmt.Errorf("raw encrypting plaintext with key version %q in project %q and location %q: %w", cryptoKeyVersionID, projectID, locationID, err)
	}

	initializationVector := encryptResp.GetInitializationVector()
	ciphertext := encryptResp.GetCiphertext()

	req := &kmspb.RawDecryptRequest{
		Name:                 name,
		Ciphertext:           ciphertext,
		InitializationVector: initializationVector,
	}

	resp, err := client.RawDecrypt(ctx, req)
	if err != nil {
		return fmt.Errorf("raw decrypting ciphertext with key version %q in project %q and location %q: %w", cryptoKeyVersionID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Decrypted plaintext: %s\n", resp.GetPlaintext())
	return nil
}

// [END cloudkms_v1_keymanagementservice_raw_decrypt]