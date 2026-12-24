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

# [START gkebackup_v1_backupforgke_backup_update]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1
from google.protobuf import field_mask_pb2

client = gke_backup_v1.BackupForGKEClient()


def update_backup(
    project_id: str, location_id: str, backup_plan_id: str, backup_id: str
) -> None:
    """Updates an existing Backup for GKE resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the Backup and BackupPlan (for example, 'us-central1').
        backup_plan_id: The caller-chosen ID of the parent BackupPlan.
        backup_id: The caller-chosen or server-assigned ID of the Backup to update.
    """
    backup = gke_backup_v1.Backup(
        name=f"projects/{project_id}/locations/{location_id}/backupPlans/{backup_plan_id}/backups/{backup_id}",
        description="Updated description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_backup(backup=backup, update_mask=update_mask)
        response = operation.result()
        print(f"Updated backup: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update backup {backup_id} in plan {backup_plan_id} "
            f"(project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_backup_update]