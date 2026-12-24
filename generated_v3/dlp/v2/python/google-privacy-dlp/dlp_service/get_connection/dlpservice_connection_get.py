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

# [START dlp_v2_dlpservice_connection_get]
import sys

import google.api_core.exceptions
from google.cloud import dlp_v2

client = dlp_v2.DlpServiceClient()


def get_connection(project_id: str, location_id: str, connection_id: str) -> None:
    """Retrieves an existing DLP connection.

    Args:
        project_id: The Google Cloud project ID that owns the connection.
        location_id: The Google Cloud region where the connection is located
          (for example, 'us-central1').
        connection_id: The server-generated ID of the DLP connection to
          retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/connections/{connection_id}"

    try:
        response = client.get_connection(request={"name": name})
        print(f"Retrieved connection: {response.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetConnection request failed for connection {connection_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dlp_v2_dlpservice_connection_get]