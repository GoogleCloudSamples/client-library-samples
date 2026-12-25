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

# [START netapp_v1_netapp_kmsconfig_update]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1
from google.protobuf import field_mask_pb2

client = netapp_v1.NetAppClient()


def update_kms_config(project_id: str, location_id: str, kms_config_id: str) -> None:
    """Updates an existing Cloud NetApp Volumes KMS configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) of the KMS config.
        kms_config_id: The ID of the KMS config to update. Sourced from an existing KmsConfig resource.
    """
    kms_config = netapp_v1.KmsConfig(
        name=f"projects/{project_id}/locations/{location_id}/kmsConfigs/{kms_config_id}",
        description="Updated KMS config description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_kms_config(
            request=netapp_v1.UpdateKmsConfigRequest(
                kms_config=kms_config,
                update_mask=update_mask,
            )
        )
        response = operation.result()
        print(f"Updated KMS config: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update KMS config {kms_config_id} in projects/{project_id}/locations/{location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_kmsconfig_update]