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

# [START sqladmin_v1beta4_sqlbackupsservice_backup_get]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4

client = sqladmin_v1beta4.SqlBackupsServiceClient(transport="rest")


def get_backup(project_id: str, backup_id: str) -> None:
    """Retrieve a Cloud SQL backup by project ID and backup ID.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        backup_id: The server-generated ID of the backup to retrieve (for example, '1234567890'). Obtain this ID from the result of a list or create backup operation.
    """
    name = f"projects/{project_id}/backups/{backup_id}"

    request = sqladmin_v1beta4.GetBackupRequest(
        name=name,
    )

    try:
        response = client.get_backup(request=request)
        print(f"Retrieved backup: {response.name}")
        print(f"Backup state: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get backup (project_id={project_id}, backup_id={backup_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlbackupsservice_backup_get]