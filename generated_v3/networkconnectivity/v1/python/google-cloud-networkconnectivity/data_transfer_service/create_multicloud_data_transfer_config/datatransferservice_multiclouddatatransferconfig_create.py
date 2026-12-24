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

# [START networkconnectivity_v1_datatransferservice_multiclouddatatransferconfig_create]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1


def create_multicloud_data_transfer_config(
    multicloud_data_transfer_config_id: str,
    project_id: str,
    location_id: str,
) -> None:
    """Creates a MulticloudDataTransferConfig resource.

    Args:
        multicloud_data_transfer_config_id: The caller-chosen ID to use for the
            MulticloudDataTransferConfig resource.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
    """
    client = networkconnectivity_v1.DataTransferServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    multicloud_data_transfer_config = (
        networkconnectivity_v1.MulticloudDataTransferConfig(
            description="Sample multicloud data transfer configuration",
        )
    )

    try:
        operation = client.create_multicloud_data_transfer_config(
            parent=parent,
            multicloud_data_transfer_config_id=multicloud_data_transfer_config_id,
            multicloud_data_transfer_config=multicloud_data_transfer_config,
        )
        response = operation.result()
        print(f"Created resource: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create MulticloudDataTransferConfig "
            f"{multicloud_data_transfer_config_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END networkconnectivity_v1_datatransferservice_multiclouddatatransferconfig_create]