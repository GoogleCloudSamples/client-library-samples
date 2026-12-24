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

# [START cloudkms_v1_keymanagementservice_decrypt]
import sys

import google.api_core.exceptions
from google.cloud import kms_v1


def decrypt(
    project_id: str,
    location_id: str,
    key_ring_id: str,
    crypto_key_id: str,
    ciphertext: bytes,
) -> None:
    """Decrypts ciphertext using Cloud Key Management Service.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Cloud KMS location ID (for example, 'global' or 'us-central1').
        key_ring_id: The identifier of the KeyRing containing the CryptoKey.
        crypto_key_id: The identifier of the CryptoKey to use for decryption.
        ciphertext: The encrypted ciphertext bytes.
    """
    client = kms_v1.KeyManagementServiceClient()

    name = f"projects/{project_id}/locations/{location_id}/keyRings/{key_ring_id}/cryptoKeys/{crypto_key_id}"

    ciphertext_bytes = (
        ciphertext.encode("utf-8")
        if isinstance(ciphertext, str)
        else ciphertext
    )

    request = kms_v1.DecryptRequest(
        name=name,
        ciphertext=ciphertext_bytes,
    )

    try:
        response = client.decrypt(request=request)
        print(f"Decrypted plaintext: {response.plaintext}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: decrypt failed for project_id={project_id} location_id={location_id} key_ring_id={key_ring_id} crypto_key_id={crypto_key_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END cloudkms_v1_keymanagementservice_decrypt]