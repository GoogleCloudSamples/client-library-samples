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

# [START dataform_v1_dataform_config_update]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1
from google.protobuf import field_mask_pb2

client = dataform_v1.DataformClient()


def update_config(
    project_id: str, location_id: str, key_ring_id: str, crypto_key_id: str
) -> None:
    """Updates the Dataform configuration for a location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dataform configuration is
          located, such as us-central1.
        key_ring_id: The identifier of the Cloud KMS key ring.
        crypto_key_id: The identifier of the Cloud KMS crypto key to configure
          as the default encryption key.
    """
    config_name = f"projects/{project_id}/locations/{location_id}/config"
    kms_key_name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/keyRings/{key_ring_id}/cryptoKeys/{crypto_key_id}"
    )

    config = dataform_v1.Config(
        name=config_name,
        default_kms_key_name=kms_key_name,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["default_kms_key_name"])

    try:
        response = client.update_config(config=config, update_mask=update_mask)
        print(f"Updated configuration: {response.name}")
        print(f"Default KMS key: {response.default_kms_key_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the KMS key ring and crypto key exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateConfig request failed for location {location_id} "
            f"in project {project_id}: {e}",
            file=sys.stderr,
        )


# [END dataform_v1_dataform_config_update]