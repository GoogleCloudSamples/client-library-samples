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

# [START gkebackup_v1_backupforgke_backupindexdownloadurl_get]
import sys

import google.api_core.exceptions
from google.cloud import gke_backup_v1

client = gke_backup_v1.BackupForGKEClient()


def get_backup_index_download_url(
    project_id: str, location_id: str, backup_plan_id: str, backup_id: str
) -> None:
    """Retrieve the download URL for a Backup resource index.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Backup is located (for example, 'us-central1').
        backup_plan_id: The client-provided or existing ID of the BackupPlan.
        backup_id: The client-provided or existing ID of the Backup.
    """
    backup = (
        f"projects/{project_id}/locations/{location_id}"
        f"/backupPlans/{backup_plan_id}/backups/{backup_id}"
    )

    request = gke_backup_v1.GetBackupIndexDownloadUrlRequest(
        backup=backup,
    )

    try:
        response = client.get_backup_index_download_url(request=request)
        print(f"Backup index download URL: {response.signed_url}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: get_backup_index_download_url failed for project_id={project_id}, "
            f"location_id={location_id}, backup_plan_id={backup_plan_id}, "
            f"backup_id={backup_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END gkebackup_v1_backupforgke_backupindexdownloadurl_get]