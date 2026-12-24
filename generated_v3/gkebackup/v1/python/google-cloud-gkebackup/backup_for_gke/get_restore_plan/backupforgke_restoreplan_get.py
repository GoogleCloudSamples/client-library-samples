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

# [START gkebackup_v1_backupforgke_restoreplan_get]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1

client = gke_backup_v1.BackupForGKEClient()


def get_restore_plan(project_id: str, location_id: str, restore_plan_id: str) -> None:
    """Retrieves details of an existing RestorePlan.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the RestorePlan is located
          (for example, 'us-central1').
        restore_plan_id: The identifier of the RestorePlan to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/restorePlans/{restore_plan_id}"

    try:
        response = client.get_restore_plan(name=name)
        print(f"Restore plan retrieved: {response.name}")
        print(f"Backup plan: {response.backup_plan}")
        print(f"Target cluster: {response.cluster}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"error: restore plan not found name={name} project_id={project_id} location_id={location_id} restore_plan_id={restore_plan_id}: {e}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get restore plan name={name} project_id={project_id} location_id={location_id} restore_plan_id={restore_plan_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_restoreplan_get]