# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START cloudkms_v1_keymanagementservice_raw_encrypt]
import sys

import google.api_core.exceptions
from google.cloud import kms_v1

client = kms_v1.KeyManagementServiceClient()


def raw_encrypt(
    project_id: str,
    location_id: str,
    key_ring_id: str,
    crypto_key_id: str,
    crypto_key_version_id: str,
) -> None:
    """Use the raw_encrypt method to encrypt data using a Cloud KMS key version.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global' or 'us-central1').
        key_ring_id: The caller-chosen identifier of the KeyRing.
        crypto_key_id: The caller-chosen identifier of the CryptoKey.
        crypto_key_version_id: The server-generated identifier of the CryptoKeyVersion.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/keyRings/{key_ring_id}/"
        f"cryptoKeys/{crypto_key_id}/cryptoKeyVersions/{crypto_key_version_id}"
    )
    plaintext = b"sample plaintext data"

    request = kms_v1.RawEncryptRequest(
        name=name,
        plaintext=plaintext,
    )

    try:
        response = client.raw_encrypt(request=request)
        print(f"Encrypted ciphertext length: {len(response.ciphertext)} bytes")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: RawEncrypt request failed for key version {crypto_key_version_id} "
            f"in key {crypto_key_id}, keyring {key_ring_id}, location {location_id}, "
            f"project {project_id}: {e}",
            file=sys.stderr,
        )
# [END cloudkms_v1_keymanagementservice_raw_encrypt]