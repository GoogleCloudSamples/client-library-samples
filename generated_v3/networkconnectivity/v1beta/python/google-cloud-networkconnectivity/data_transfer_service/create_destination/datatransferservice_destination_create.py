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

# [START networkconnectivity_v1beta_datatransferservice_destination_create]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1beta

client = networkconnectivity_v1beta.DataTransferServiceClient()


def create_destination(
    destination_id: str,
    project_id: str,
    location_id: str,
    multicloud_data_transfer_config_id: str,
) -> None:
    """Creates a destination under a MulticloudDataTransferConfig resource.

    Args:
        destination_id: The caller-specified ID to assign to the new Destination
          resource (for example, 'example-destination').
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location/region of the parent
          MulticloudDataTransferConfig resource.
        multicloud_data_transfer_config_id: The identifier of the parent
          MulticloudDataTransferConfig resource.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"multicloudDataTransferConfigs/{multicloud_data_transfer_config_id}"
    )
    destination = networkconnectivity_v1beta.Destination(
        description="Destination for multicloud data transfer",
        ip_prefix="192.0.2.0/24",
        endpoints=[
            networkconnectivity_v1beta.Destination.DestinationEndpoint(
                asn=16509,
                csp="AWS",
            )
        ],
    )

    try:
        operation = client.create_destination(
            parent=parent,
            destination_id=destination_id,
            destination=destination,
        )
        response = operation.result()
        print(f"Created destination: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"IP prefix: {response.ip_prefix}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create destination '{destination_id}' in "
            f"project '{project_id}', location '{location_id}', "
            f"config '{multicloud_data_transfer_config_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END networkconnectivity_v1beta_datatransferservice_destination_create]