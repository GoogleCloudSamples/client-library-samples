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

# [START networkconnectivity_v1beta_transportmanager_remotetransportprofile_get]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1beta

client = networkconnectivity_v1beta.TransportManagerClient()


def get_remote_transport_profile(
    project_id: str, location_id: str, remote_transport_profile_id: str
) -> None:
    """Use the get_remote_transport_profile method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region.
        remote_transport_profile_id: The identifier of the remote transport profile, typically discovered by listing available remote transport profiles.
    """
    name = f"projects/{project_id}/locations/{location_id}/remoteTransportProfiles/{remote_transport_profile_id}"

    try:
        response = client.get_remote_transport_profile(name=name)
        print(f"Retrieved remote transport profile: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetRemoteTransportProfile request failed for profile {remote_transport_profile_id} "
            f"in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networkconnectivity_v1beta_transportmanager_remotetransportprofile_get]