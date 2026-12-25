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

# [START gkebackup_v1_backupforgke_restoreplan_delete]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1

client = gke_backup_v1.BackupForGKEClient()


def delete_restore_plan(
    project_id: str, location_id: str, restore_plan_id: str
) -> None:
    """Deletes an existing RestorePlan in Backup for GKE.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the RestorePlan is located (for example, 'us-central1').
        restore_plan_id: The client-provided identifier of the RestorePlan to delete. Must be 1 to 63 characters long consisting of lowercase letters, numbers, and hyphens, starting with a letter and ending with a letter or number (for example, 'example-restore-plan').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/restorePlans/{restore_plan_id}"
    )

    try:
        operation = client.delete_restore_plan(name=name)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        operation.result()
        print(f"Successfully deleted RestorePlan: {name}")
    except google.api_core.exceptions.NotFound as error:
        print(
            f"error: RestorePlan not found (project_id={project_id}, location_id={location_id}, restore_plan_id={restore_plan_id}): {error.message}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: Failed to delete RestorePlan (project_id={project_id}, location_id={location_id}, restore_plan_id={restore_plan_id}): {error.message}",
            file=sys.stderr,
        )
        raise


# [END gkebackup_v1_backupforgke_restoreplan_delete]