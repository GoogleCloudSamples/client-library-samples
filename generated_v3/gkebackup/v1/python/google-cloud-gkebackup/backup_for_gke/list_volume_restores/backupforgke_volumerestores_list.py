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

# [START gkebackup_v1_backupforgke_volumerestores_list]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1

client = gke_backup_v1.BackupForGKEClient()


def list_volume_restores(
    project_id: str, location_id: str, restore_plan_id: str, restore_id: str
) -> None:
    """Lists volume restores for an existing restore in Backup for GKE.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the Restore resides (for
          example, 'us-central1').
        restore_plan_id: The client-provided identifier of the parent
          RestorePlan (for example, 'example-restore-plan').
        restore_id: The client-provided identifier of the parent Restore (for
          example, 'example-restore').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"restorePlans/{restore_plan_id}/restores/{restore_id}"
    )

    request = gke_backup_v1.ListVolumeRestoresRequest(
        parent=parent,
    )

    try:
        response = client.list_volume_restores(request=request)
        count = 0
        for volume_restore in response:
            count += 1
            print(f"Create Time: {volume_restore.create_time}")
            print(f"Name: {volume_restore.name}")
            print(f"State: {volume_restore.state.name}")
        print(f"Listed {count} volume restore(s) for restore: {restore_id}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: list_volume_restores failed for project_id={project_id}, "
            f"location_id={location_id}, restore_plan_id={restore_plan_id}, "
            f"restore_id={restore_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END gkebackup_v1_backupforgke_volumerestores_list]