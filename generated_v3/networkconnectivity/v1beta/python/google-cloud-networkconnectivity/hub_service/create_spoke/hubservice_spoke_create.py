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

# [START networkconnectivity_v1beta_hubservice_spoke_create]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1beta

client = networkconnectivity_v1beta.HubServiceClient()


def create_spoke(
    spoke_id: str, project_id: str, location_id: str, hub_id: str, network_id: str
) -> None:
    """Creates a spoke in Network Connectivity Center.

    Args:
        spoke_id: A caller-chosen unique identifier for the spoke.
        project_id: The Google Cloud project ID.
        location_id: The location or region for the spoke (for example, 'us-central1' or 'global').
        hub_id: The ID of the Network Connectivity Center hub to attach the spoke to.
        network_id: The identifier of the VPC network to associate with the spoke (for example, 'default').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    spoke = networkconnectivity_v1beta.Spoke(
        hub=f"projects/{project_id}/locations/global/hubs/{hub_id}",
        linked_vpc_network=networkconnectivity_v1beta.LinkedVpcNetwork(
            uri=f"projects/{project_id}/global/networks/{network_id}",
        ),
    )

    try:
        operation = client.create_spoke(
            parent=parent,
            spoke_id=spoke_id,
            spoke=spoke,
        )
        response = operation.result()
        print(f"Created spoke: {response.name}")
        print(f"Spoke state: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create spoke {spoke_id!r} in project {project_id!r} "
            f"location {location_id!r} for hub {hub_id!r}: {error}",
            file=sys.stderr,
        )
        raise
# [END networkconnectivity_v1beta_hubservice_spoke_create]