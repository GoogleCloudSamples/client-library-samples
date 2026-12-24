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

# [START networkconnectivity_v1beta_datatransferservice_destination_get]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1beta

client = networkconnectivity_v1beta.DataTransferServiceClient()


def get_destination(
    project_id: str,
    location_id: str,
    multicloud_data_transfer_config_id: str,
    destination_id: str,
) -> None:
    """Retrieves a destination resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region (for example, 'global'
          or a supported regional location).
        multicloud_data_transfer_config_id: The ID of the parent
          MulticloudDataTransferConfig resource.
        destination_id: The ID of the Destination resource to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"multicloudDataTransferConfigs/{multicloud_data_transfer_config_id}/"
        f"destinations/{destination_id}"
    )

    request = networkconnectivity_v1beta.GetDestinationRequest(name=name)

    try:
        response = client.get_destination(request=request)
        print(f"Destination retrieved: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"IP Prefix: {response.ip_prefix}")
        print(f"UID: {response.uid}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get destination {destination_id} in "
            f"project={project_id}, location={location_id}, "
            f"config={multicloud_data_transfer_config_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END networkconnectivity_v1beta_datatransferservice_destination_get]