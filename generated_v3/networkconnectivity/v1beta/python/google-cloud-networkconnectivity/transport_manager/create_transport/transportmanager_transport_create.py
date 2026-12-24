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

# [START networkconnectivity_v1beta_transportmanager_transport_create]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1beta


def create_transport(
    transport_id: str,
    project_id: str,
    location_id: str,
    remote_profile_id: str,
) -> None:
    """Creates a Transport resource in Google Cloud.

    Args:
        transport_id: Unique identifier for the transport.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the transport.
        remote_profile_id: The remote transport profile identifier.
    """
    client = networkconnectivity_v1beta.TransportManagerClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    transport = networkconnectivity_v1beta.Transport(
        description="Sample Transport",
        bandwidth=networkconnectivity_v1beta.Transport.Bandwidth.BPS_1G,
        network=f"projects/{project_id}/global/networks/default",
        remote_account_id="123456789012",
        remote_profile=(
            f"projects/{project_id}/locations/{location_id}"
            f"/remoteTransportProfiles/{remote_profile_id}"
        ),
    )

    try:
        operation = client.create_transport(
            parent=parent,
            transport_id=transport_id,
            transport=transport,
        )
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Bandwidth: {response.bandwidth.name}")
        print(f"Description: {response.description}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create transport '{transport_id}' in project "
            f"'{project_id}' location '{location_id}': {exc}",
            file=sys.stderr,
        )
        raise
# [END networkconnectivity_v1beta_transportmanager_transport_create]