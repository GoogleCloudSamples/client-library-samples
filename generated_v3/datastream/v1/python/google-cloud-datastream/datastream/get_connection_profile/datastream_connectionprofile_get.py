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

# [START datastream_v1_datastream_connectionprofile_get]
import sys

import google.api_core.exceptions
from google.cloud import datastream_v1

client = datastream_v1.DatastreamClient()


def get_connection_profile(
    project_id: str, location_id: str, connection_profile_id: str
) -> None:
    """Use the get_connection_profile method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the connection profile.
        connection_profile_id: The ID of the connection profile to retrieve (caller-chosen when created).
    """
    name = f"projects/{project_id}/locations/{location_id}/connectionProfiles/{connection_profile_id}"

    try:
        response = client.get_connection_profile(name=name)
        print(f"Retrieved connection profile: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: Failed to retrieve connection profile {connection_profile_id} "
            f"in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END datastream_v1_datastream_connectionprofile_get]