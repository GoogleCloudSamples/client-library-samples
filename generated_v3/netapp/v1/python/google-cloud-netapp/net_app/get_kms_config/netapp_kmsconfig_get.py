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

# [START netapp_v1_netapp_kmsconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def get_kms_config(project_id: str, location_id: str, kms_config_id: str) -> None:
    """Retrieves details of a Cloud NetApp Volumes KMS config.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location/region.
        kms_config_id: The identifier of the KMS config.
    """
    name = f"projects/{project_id}/locations/{location_id}/kmsConfigs/{kms_config_id}"

    request = netapp_v1.GetKmsConfigRequest(
        name=name,
    )

    try:
        response = client.get_kms_config(request=request)
        print(f"Retrieved KMS config: {response.name}")
        print(f"Crypto Key Name: {response.crypto_key_name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get KMS config {kms_config_id} in project {project_id}, location {location_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END netapp_v1_netapp_kmsconfig_get]