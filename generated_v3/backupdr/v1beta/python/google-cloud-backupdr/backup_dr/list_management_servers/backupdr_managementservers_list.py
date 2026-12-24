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

# [START backupdr_v1beta_backupdr_managementservers_list]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1beta


def list_management_servers(project_id: str, location_id: str) -> None:
    """Lists management servers in a specified location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the management servers are
            located (for example, 'us-central1'), or '-' to list across all
            locations.
    """
    client = backupdr_v1beta.BackupDRClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    request = backupdr_v1beta.ListManagementServersRequest(
        parent=parent,
    )

    try:
        page_result = client.list_management_servers(request=request)
        found = False
        for server in page_result:
            print(f"Management server: {server.name}")
            found = True

        if not found:
            print(f"No management servers found in {location_id}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the specified project and location exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListManagementServers request failed for project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END backupdr_v1beta_backupdr_managementservers_list]