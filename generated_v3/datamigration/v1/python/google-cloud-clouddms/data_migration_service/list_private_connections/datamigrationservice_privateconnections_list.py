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

# [START datamigration_list_private_connections]
import sys

import google.api_core.exceptions
from google.cloud import clouddms_v1


def list_private_connections(project_id: str, location_id: str) -> None:
    """Lists private connections in a specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
    """
    client = clouddms_v1.DataMigrationServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    request = clouddms_v1.ListPrivateConnectionsRequest(
        parent=parent,
    )

    try:
        response = client.list_private_connections(request=request)
        for private_connection in response:
            print(f"Name: {private_connection.name}")
            print(f"Display Name: {private_connection.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the project and location exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListPrivateConnections request failed for project {project_id} in location {location_id}: {e}",
            file=sys.stderr,
        )
# [END datamigration_list_private_connections]