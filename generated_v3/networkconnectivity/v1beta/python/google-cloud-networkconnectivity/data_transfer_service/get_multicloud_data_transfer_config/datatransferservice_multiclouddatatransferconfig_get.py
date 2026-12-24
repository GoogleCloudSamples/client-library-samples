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

# [START networkconnectivity_v1beta_datatransferservice_multiclouddatatransferconfig_get]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1beta

client = networkconnectivity_v1beta.DataTransferServiceClient()


def get_multicloud_data_transfer_config(
    project_id: str,
    location_id: str,
    multicloud_data_transfer_config_id: str,
) -> None:
    """Retrieve a MulticloudDataTransferConfig resource by name.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the MulticloudDataTransferConfig.
        multicloud_data_transfer_config_id: The ID of the MulticloudDataTransferConfig resource.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"multicloudDataTransferConfigs/{multicloud_data_transfer_config_id}"
    )

    request = networkconnectivity_v1beta.GetMulticloudDataTransferConfigRequest(
        name=name,
    )

    try:
        response = client.get_multicloud_data_transfer_config(request=request)
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get MulticloudDataTransferConfig "
            f"(project_id={project_id}, location_id={location_id}, "
            f"multicloud_data_transfer_config_id={multicloud_data_transfer_config_id}): {error}",
            file=sys.stderr,
        )
        raise

    print(f"Resource ID: {response.name}")
    print(f"Creation Date: {response.create_time}")
    print(f"Description: {response.description}")
    print(f"UID: {response.uid}")
# [END networkconnectivity_v1beta_datatransferservice_multiclouddatatransferconfig_get]