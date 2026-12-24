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

// [START cloudkms_v1_keymanagementservice_import_crypto_key_version]

import (
	"context"
	"fmt"
	"io"

	cloudkms "cloud.google.com/go/kms/apiv1"
	"cloud.google.com/go/kms/apiv1/kmspb"
)

// importCryptoKeyVersion imports wrapped key material into Cloud KMS.
func importCryptoKeyVersion(ctx context.Context, w io.Writer, projectID string, locationID string, keyRingID string, cryptoKeyID string, importJobID string, wrappedKey string) error {
	algorithm := kmspb.CryptoKeyVersion_GOOGLE_SYMMETRIC_ENCRYPTION
	parent := fmt.Sprintf("projects/%s/locations/%s/keyRings/%s/cryptoKeys/%s", projectID, locationID, keyRingID, cryptoKeyID)
	importJob := fmt.Sprintf("projects/%s/locations/%s/keyRings/%s/importJobs/%s", projectID, locationID, keyRingID, importJobID)

	client, err := cloudkms.NewKeyManagementClient(ctx)
	if err != nil {
		return fmt.Errorf("cloudkms.NewKeyManagementClient: %w", err)
	}
	defer client.Close()

	req := &kmspb.ImportCryptoKeyVersionRequest{
		Parent:    parent,
		Algorithm: algorithm,
		ImportJob: importJob,
		WrappedKeyMaterial: &kmspb.ImportCryptoKeyVersionRequest_RsaAesWrappedKey{
			RsaAesWrappedKey: []byte(wrappedKey),
		},
	}

	resp, err := client.ImportCryptoKeyVersion(ctx, req)
	if err != nil {
		return fmt.Errorf("ImportCryptoKeyVersion: %w", err)
	}

	fmt.Fprintf(w, "Imported crypto key version: %s\n", resp.GetName())
	return nil
}

// [END cloudkms_v1_keymanagementservice_import_crypto_key_version]