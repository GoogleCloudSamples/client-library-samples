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

# [START networkconnectivity_v1beta_datatransferservice_multiclouddatatransferconfig_create]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1beta


def create_multicloud_data_transfer_config(
    multicloud_data_transfer_config_id: str,
    project_id: str,
    location_id: str,
) -> None:
    """Creates a MulticloudDataTransferConfig resource.

    Args:
        multicloud_data_transfer_config_id: The ID to use for the
          MulticloudDataTransferConfig resource, which becomes the final
          component of the resource name.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'europe-west1').
    """
    client = networkconnectivity_v1beta.DataTransferServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    multicloud_data_transfer_config = (
        networkconnectivity_v1beta.MulticloudDataTransferConfig(
            description="Example Multicloud Data Transfer configuration",
            labels={"environment": "example-env"},
        )
    )

    try:
        operation = client.create_multicloud_data_transfer_config(
            parent=parent,
            multicloud_data_transfer_config_id=multicloud_data_transfer_config_id,
            multicloud_data_transfer_config=multicloud_data_transfer_config,
        )
        response = operation.result()
        print(f"Created multicloud data transfer config: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create multicloud data transfer config "
            f"project_id={project_id} location_id={location_id} "
            f"multicloud_data_transfer_config_id={multicloud_data_transfer_config_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END networkconnectivity_v1beta_datatransferservice_multiclouddatatransferconfig_create]