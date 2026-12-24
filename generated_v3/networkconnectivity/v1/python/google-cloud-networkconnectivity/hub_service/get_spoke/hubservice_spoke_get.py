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

# [START networkconnectivity_v1_hubservice_spoke_get]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1

client = networkconnectivity_v1.HubServiceClient()


def get_spoke(project_id: str, location_id: str, spoke_id: str) -> None:
    """Retrieve details of a Network Connectivity Center spoke.

    Args:
        project_id: The Google Cloud project ID containing the spoke.
        location_id: The location of the spoke (for example, 'global' or a region like 'us-central1').
        spoke_id: The identifier of the Network Connectivity Center spoke.
    """
    name = f"projects/{project_id}/locations/{location_id}/spokes/{spoke_id}"

    try:
        response = client.get_spoke(name=name)
        print(f"Retrieved spoke: {response.name}")
        print(f"State: {response.state}")
        print(f"Hub: {response.hub}")
    except google.api_core.exceptions.NotFound as err:
        print(
            f"error: spoke {spoke_id} not found in {project_id}/{location_id}: {err}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to retrieve spoke {spoke_id} in {project_id}/{location_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END networkconnectivity_v1_hubservice_spoke_get]