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

# [START gkebackup_v1_backupforgke_restores_list]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1

client = gke_backup_v1.BackupForGKEClient()


def list_restores(project_id: str, location_id: str, restore_plan_id: str) -> None:
    """List Restores for a specified RestorePlan.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the RestorePlan is located (for example, 'us-central1').
        restore_plan_id: The client-assigned ID of the RestorePlan (for example, 'example-restoreplan-id').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/restorePlans/{restore_plan_id}"
    )

    request = gke_backup_v1.ListRestoresRequest(parent=parent)

    try:
        response = client.list_restores(request=request)
        count = 0
        for restore in response:
            count += 1
            print(f"create_time: {restore.create_time}")
            print(f"name: {restore.name}")
            print(f"state: {restore.state.name}")
            print(f"uid: {restore.uid}")
        if count == 0:
            print(f"No restores found for restore plan: {restore_plan_id}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list restores for project={project_id} location={location_id} restore_plan={restore_plan_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_restores_list]