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

# [START gkebackup_v1_backupforgke_restore_delete]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1

client = gke_backup_v1.BackupForGKEClient()


def delete_restore(
    project_id: str, location_id: str, restore_plan_id: str, restore_id: str
) -> None:
    """Deletes an existing Restore resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        restore_plan_id: ID of the RestorePlan (for example, 'example-restoreplan-id')
        restore_id: ID of the Restore (for example, 'example-restore-id')
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"restorePlans/{restore_plan_id}/restores/{restore_id}"
    )

    request = gke_backup_v1.DeleteRestoreRequest(
        name=name,
    )

    try:
        operation = client.delete_restore(request=request)
        print(f"Waiting for operation to complete: {operation.operation.name}")

        operation.result()
        print(f"Successfully deleted Restore: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete Restore {restore_id} in RestorePlan "
            f"{restore_plan_id} (project_id={project_id}, location_id={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_restore_delete]