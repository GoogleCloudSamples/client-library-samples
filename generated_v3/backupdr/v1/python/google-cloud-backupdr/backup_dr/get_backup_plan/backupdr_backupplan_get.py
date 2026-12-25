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

# [START backupdr_v1_backupdr_backupplan_get]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1

client = backupdr_v1.BackupDRClient()


def get_backup_plan(project_id: str, location_id: str, backup_plan_id: str) -> None:
    """Retrieves an existing BackupPlan.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        backup_plan_id: The ID of the BackupPlan to retrieve. Must start with a lowercase letter followed by up to 62 lowercase letters, numbers, or hyphens (pattern `[a-z][a-z0-9-]{0,62}`).
    """
    name = f"projects/{project_id}/locations/{location_id}/backupPlans/{backup_plan_id}"

    request = backupdr_v1.GetBackupPlanRequest(
        name=name,
    )

    try:
        response = client.get_backup_plan(request=request)
        print(f"Retrieved BackupPlan: {response.name}")
        print(f"Resource type: {response.resource_type}")
        print(f"Backup vault: {response.backup_vault}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve backup plan {backup_plan_id} in project {project_id}, location {location_id}: {error.message}",
            file=sys.stderr,
        )
        raise


# [END backupdr_v1_backupdr_backupplan_get]