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

# [START cloudkms_v1_ekmservice_ekmconnections_list]
import sys

import google.api_core.exceptions
from google.cloud import kms_v1


def list_ekm_connections(project_id: str, location_id: str) -> None:
    """Lists Cloud EKM connections in a specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
    """
    client = kms_v1.EkmServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    request = kms_v1.ListEkmConnectionsRequest(
        parent=parent,
    )

    try:
        response = client.list_ekm_connections(request=request)
        has_connections = False
        for connection in response:
            print(f"Name: {connection.name}")
            has_connections = True
        if not has_connections:
            print("No EKM connections found.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListEkmConnections request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END cloudkms_v1_ekmservice_ekmconnections_list]