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

# [START gkebackup_v1_backupforgke_restore_create]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1

client = gke_backup_v1.BackupForGKEClient()


def create_restore(
    project_id: str,
    location_id: str,
    restore_plan_id: str,
    restore_id: str,
    backup_id: str,
) -> None:
    """Creates a Restore resource under a parent RestorePlan.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the RestorePlan is located (for example, 'us-central1').
        restore_plan_id: The ID of the parent RestorePlan (for example, 'example-restoreplan-id').
        restore_id: The client-provided short name for the Restore resource. Must be 1 to 63 lowercase ASCII letters, numbers, and dashes, starting with a letter and ending with a letter or number (for example, 'example-restore-id').
        backup_id: The ID or full resource name of the source Backup from which this Restore restores (for example, 'example-backup-id').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/restorePlans/{restore_plan_id}"
    )

    restore = gke_backup_v1.Restore(
        backup=backup_id,
        description="Restored from Backup via Backup for GKE API",
    )

    try:
        operation = client.create_restore(
            parent=parent,
            restore=restore,
            restore_id=restore_id,
        )
        response = operation.result()
        print(f"Created restore: {response.name}")
        print(f"Restore state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create restore {restore_id} in project {project_id}, location {location_id}, restore_plan {restore_plan_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_restore_create]