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

# [START netapp_v1_netapp_activedirectory_get]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def get_active_directory(project_id: str, location_id: str, active_directory_id: str) -> None:
    """Use the get_active_directory method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Cloud NetApp location name.
        active_directory_id: The caller-specified identifier of the Active Directory.
    """
    name = f"projects/{project_id}/locations/{location_id}/activeDirectories/{active_directory_id}"

    request = netapp_v1.GetActiveDirectoryRequest(
        name=name,
    )

    try:
        response = client.get_active_directory(request=request)
        print(f"Retrieved Active Directory: {response.name}")
        print(f"Domain: {response.domain}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetActiveDirectory request failed for active directory {active_directory_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END netapp_v1_netapp_activedirectory_get]