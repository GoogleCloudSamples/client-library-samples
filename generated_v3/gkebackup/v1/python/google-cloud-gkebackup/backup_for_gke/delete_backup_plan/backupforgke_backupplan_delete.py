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

# [START gkebackup_v1_backupforgke_backupplan_delete]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1

client = gke_backup_v1.BackupForGKEClient()


def delete_backup_plan(
    project_id: str, location_id: str, backup_plan_id: str
) -> None:
    """Deletes an existing BackupPlan.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        backup_plan_id: The client-provided identifier of the existing BackupPlan to delete (for example, 'example-backup-plan').
    """
    name = f"projects/{project_id}/locations/{location_id}/backupPlans/{backup_plan_id}"

    try:
        operation = client.delete_backup_plan(name=name)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        operation.result()
        print(f"Deleted backup plan: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete backup plan (project_id={project_id}, location_id={location_id}, backup_plan_id={backup_plan_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_backupplan_delete]