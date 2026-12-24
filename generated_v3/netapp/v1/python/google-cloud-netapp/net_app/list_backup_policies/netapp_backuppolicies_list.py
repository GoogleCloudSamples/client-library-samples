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

# [START netapp_v1_netapp_backuppolicies_list]
import sys

import google.api_core.exceptions
from google.cloud import netapp_v1

client = netapp_v1.NetAppClient()


def list_backup_policies(project_id: str, location_id: str) -> None:
    """Lists backup policies in a given project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region where the backup policies are located.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = netapp_v1.ListBackupPoliciesRequest(
        parent=parent,
    )

    try:
        response = client.list_backup_policies(request=request)
        for policy in response:
            print(f"Backup policy: {policy.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListBackupPolicies request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END netapp_v1_netapp_backuppolicies_list]