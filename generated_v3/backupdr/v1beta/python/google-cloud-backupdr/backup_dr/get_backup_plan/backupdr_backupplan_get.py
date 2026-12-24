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

# [START backupdr_v1beta_backupdr_backupplan_get]
import sys

import google.api_core.exceptions
from google.cloud import backupdr_v1beta

client = backupdr_v1beta.BackupDRClient()


def get_backup_plan(project_id: str, location_id: str, backup_plan_id: str) -> None:
    """Retrieves a BackupDR BackupPlan.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the BackupPlan is located (for example, 'us-central1').
        backup_plan_id: The ID of the BackupPlan to retrieve. The ID must start with a lowercase letter followed by up to 62 lowercase letters, numbers, or hyphens.
    """
    name = f"projects/{project_id}/locations/{location_id}/backupPlans/{backup_plan_id}"

    request = backupdr_v1beta.GetBackupPlanRequest(name=name)

    try:
        response = client.get_backup_plan(request=request)
        print(f"Backup Plan Name: {response.name}")
        print(f"Backup Vault: {response.backup_vault}")
        print(f"Create Time: {response.create_time}")
        print(f"Resource Type: {response.resource_type}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve BackupPlan {backup_plan_id} in "
            f"project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END backupdr_v1beta_backupdr_backupplan_get]