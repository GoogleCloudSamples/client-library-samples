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

# [START networkconnectivity_v1beta_datatransferservice_destinations_list]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1beta

client = networkconnectivity_v1beta.DataTransferServiceClient()


def list_destinations(
    project_id: str, location_id: str, multicloud_data_transfer_config_id: str
) -> None:
    """List destinations for a multicloud data transfer configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the transfer
          configuration.
        multicloud_data_transfer_config_id: The ID of the parent
          MulticloudDataTransferConfig resource.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"multicloudDataTransferConfigs/{multicloud_data_transfer_config_id}"
    )

    try:
        response = client.list_destinations(parent=parent)
        for destination in response:
            print(f"Destination: {destination.name}")
            print(f"Create time: {destination.create_time}")
            print(f"IP prefix: {destination.ip_prefix}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: list_destinations failed for project_id={project_id}, "
            f"location_id={location_id}, "
            f"multicloud_data_transfer_config_id={multicloud_data_transfer_config_id}: "
            f"{error}",
            file=sys.stderr,
        )
        raise


# [END networkconnectivity_v1beta_datatransferservice_destinations_list]