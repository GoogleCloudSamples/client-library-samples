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

# [START gkebackup_v1_backupforgke_volumebackup_get]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1


def get_volume_backup(
    project_id: str,
    location_id: str,
    backup_plan_id: str,
    backup_id: str,
    volume_backup_id: str,
) -> None:
    """Retrieves a VolumeBackup resource from Backup for GKE.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the resources reside (for example, 'us-central1').
        backup_plan_id: The identifier of the BackupPlan (for example, 'example-backup-plan').
        backup_id: The identifier of the parent Backup resource (for example, 'example-backup').
        volume_backup_id: The identifier of the VolumeBackup resource (for example, 'example-volume-backup-id').
    """
    client = gke_backup_v1.BackupForGKEClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"backupPlans/{backup_plan_id}/backups/{backup_id}/"
        f"volumeBackups/{volume_backup_id}"
    )

    try:
        response = client.get_volume_backup(name=name)
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get VolumeBackup for project_id={project_id}, "
            f"location={location_id}, backup_plan_id={backup_plan_id}, "
            f"backup_id={backup_id}, volume_backup_id={volume_backup_id}: {err}",
            file=sys.stderr,
        )
        raise

    print(f"Resource ID: {response.uid}")
    print(f"Name: {response.name}")
    print(f"Create Time: {response.create_time}")
    print(f"Disk Size Bytes: {response.disk_size_bytes}")
    print(f"State: {response.state.name}")
    print(f"Storage Bytes: {response.storage_bytes}")
# [END gkebackup_v1_backupforgke_volumebackup_get]