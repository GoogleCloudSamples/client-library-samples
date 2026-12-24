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

# [START gkebackup_v1_backupforgke_restore_get]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1

client = gke_backup_v1.BackupForGKEClient()


def get_restore(
    project_id: str,
    location_id: str,
    restore_plan_id: str,
    restore_id: str,
) -> None:
    """Retrieves details of an existing Restore resource in Backup for GKE.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Restore and RestorePlan reside (for example, 'us-central1').
        restore_plan_id: The client-provided identifier of the parent RestorePlan.
        restore_id: The client-provided identifier of the Restore to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"restorePlans/{restore_plan_id}/restores/{restore_id}"
    )

    request = gke_backup_v1.GetRestoreRequest(name=name)

    try:
        response = client.get_restore(request=request)
        print(f"Restore name: {response.name}")
        print(f"Restore state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get restore {restore_id} in restore plan {restore_plan_id} "
            f"for project {project_id} in {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_restore_get]