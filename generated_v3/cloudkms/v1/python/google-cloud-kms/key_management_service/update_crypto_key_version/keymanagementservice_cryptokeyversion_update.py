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

# [START cloudkms_v1_keymanagementservice_cryptokeyversion_update]
import sys

import google.api_core.exceptions
from google.cloud import kms_v1
from google.protobuf import field_mask_pb2

client = kms_v1.KeyManagementServiceClient()


def update_crypto_key_version(
    project_id: str,
    location_id: str,
    key_ring_id: str,
    crypto_key_id: str,
    crypto_key_version_id: str,
) -> None:
    """Updates the state of an existing CryptoKeyVersion to DISABLED.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Cloud KMS location ID (for example, 'global' or 'us-central1').
        key_ring_id: The caller-chosen identifier of the KeyRing.
        crypto_key_id: The caller-chosen identifier of the CryptoKey.
        crypto_key_version_id: The server-generated ID or version number of the CryptoKeyVersion (for example, '1'). Version aliases such as 'latest' are not supported.
    """
    version_name = client.crypto_key_version_path(
        project_id,
        location_id,
        key_ring_id,
        crypto_key_id,
        crypto_key_version_id,
    )

    crypto_key_version = kms_v1.CryptoKeyVersion(
        name=version_name,
        state=kms_v1.CryptoKeyVersion.CryptoKeyVersionState.DISABLED,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["state"])

    try:
        response = client.update_crypto_key_version(
            crypto_key_version=crypto_key_version,
            update_mask=update_mask,
        )
        print(f"Updated CryptoKeyVersion: {response.name}")
        print(f"Current state: {response.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateCryptoKeyVersion request failed for key version {crypto_key_version_id} on key {crypto_key_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )


# [END cloudkms_v1_keymanagementservice_cryptokeyversion_update]