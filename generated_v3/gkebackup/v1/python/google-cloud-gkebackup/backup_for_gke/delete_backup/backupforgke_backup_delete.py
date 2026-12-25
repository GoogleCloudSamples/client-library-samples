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

# [START gkebackup_v1_backupforgke_backup_delete]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1

client = gke_backup_v1.BackupForGKEClient()


def delete_backup(
    project_id: str, location_id: str, backup_plan_id: str, backup_id: str
) -> None:
    """Deletes an existing Backup resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        backup_plan_id: ID of the BackupPlan (for example, 'example-backupplan-id')
        backup_id: ID of the Backup (for example, 'example-backup-id')
    """
    name = f"projects/{project_id}/locations/{location_id}/backupPlans/{backup_plan_id}/backups/{backup_id}"

    try:
        operation = client.delete_backup(name=name)
        operation.result()
        print(f"Deleted backup: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete backup {backup_id} in backup plan {backup_plan_id} (project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_backup_delete]