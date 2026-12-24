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

# [START netapp_v1_netapp_kmsconfig_create]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1


def create_kms_config(
    kms_config_id: str, project_id: str, location_id: str, crypto_key_id: str
) -> None:
    """Creates a Cloud NetApp Volumes KMS configuration.

    Args:
        kms_config_id: Caller-chosen ID of the KMS config to create (for
            example, 'example-kms-config'). Must contain only letters, numbers,
            and hyphens, start with a letter, end with a letter or number, and
            be up to 63 characters.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region (for example, 'us-central1')
            where the KMS config is created.
        crypto_key_id: The full resource name of the Cloud KMS CryptoKey (for
            example,
            'projects/example-project/locations/us-central1/keyRings/example-keyring/cryptoKeys/example-key').
    """
    client = netapp_v1.NetAppClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    kms_config = netapp_v1.KmsConfig(
        crypto_key_name=crypto_key_id,
        description="Customer-managed encryption key configuration",
    )

    try:
        operation = client.create_kms_config(
            parent=parent,
            kms_config_id=kms_config_id,
            kms_config=kms_config,
        )
        response = operation.result()
        print(f"Created KMS config: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create KMS config {kms_config_id} in "
            f"project={project_id} location={location_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END netapp_v1_netapp_kmsconfig_create]