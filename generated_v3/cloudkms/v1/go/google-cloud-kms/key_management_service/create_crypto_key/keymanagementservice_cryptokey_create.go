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

// [START cloudkms_v1_keymanagementservice_cryptokey_create]

import (
	"context"
	"fmt"
	"io"

	kms "cloud.google.com/go/kms/apiv1"
	"cloud.google.com/go/kms/apiv1/kmspb"
)

// createCryptoKey creates a symmetric encryption key in Cloud KMS.
func createCryptoKey(ctx context.Context, w io.Writer, cryptoKeyID string, projectID string, locationID string, keyRingID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s/keyRings/%s", projectID, locationID, keyRingID)
	cryptoKey := &kmspb.CryptoKey{
		Purpose: kmspb.CryptoKey_ENCRYPT_DECRYPT,
		VersionTemplate: &kmspb.CryptoKeyVersionTemplate{
			Algorithm: kmspb.CryptoKeyVersion_GOOGLE_SYMMETRIC_ENCRYPTION,
		},
	}

	client, err := kms.NewKeyManagementClient(ctx)
	if err != nil {
		return fmt.Errorf("creating KeyManagementClient: %w", err)
	}
	defer client.Close()

	req := &kmspb.CreateCryptoKeyRequest{
		Parent:      parent,
		CryptoKeyId: cryptoKeyID,
		CryptoKey:   cryptoKey,
	}

	resp, err := client.CreateCryptoKey(ctx, req)
	if err != nil {
		return fmt.Errorf("creating crypto key %q in key ring %q in project %q, location %q: %w", cryptoKeyID, keyRingID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created crypto key: %s\n", resp.GetName())
	return nil
}

// [END cloudkms_v1_keymanagementservice_cryptokey_create]