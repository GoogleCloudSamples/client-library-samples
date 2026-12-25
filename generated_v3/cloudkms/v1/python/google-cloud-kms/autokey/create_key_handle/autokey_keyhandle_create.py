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

# [START cloudkms_v1_autokey_keyhandle_create]
import sys

import google.api_core.exceptions
from google.cloud import kms_v1

client = kms_v1.AutokeyClient()


def create_key_handle(project_id: str, location_id: str, key_handle_id: str) -> None:
    """Use the create_key_handle method

    Args:
        project_id: The Google Cloud project ID in which to create the KeyHandle.
        location_id: The Google Cloud region where the KeyHandle will be created (for example, 'us-central1').
        key_handle_id: The caller-chosen identifier for the KeyHandle resource (for example, 'key-handle-test'). If omitted, the server generates a UUID.
    """
    key_handle = kms_v1.KeyHandle(
        resource_type_selector="compute.googleapis.com/Disk"
    )
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        operation = client.create_key_handle(
            parent=parent,
            key_handle_id=key_handle_id,
            key_handle=key_handle,
        )
        response = operation.result()
        print(f"Created key handle: {response.name}")
        print(f"Provisioned CryptoKey: {response.kms_key}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify the key handle ID is unique in this location: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateKeyHandle request failed for key handle {key_handle_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END cloudkms_v1_autokey_keyhandle_create]