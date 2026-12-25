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

# [START sqladmin_v1beta4_sqlbackupsservice_backup_delete]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def delete_backup(project_id: str, backup_id: str) -> None:
    """Deletes a Cloud SQL backup.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        backup_id: The server-generated ID of the backup to delete (for example,
          '1712345678901'). Read this ID from an existing Backup resource or a
          ListBackups response.
    """
    client = sqladmin_v1beta4.SqlBackupsServiceClient(transport="rest")
    name = f"projects/{project_id}/backups/{backup_id}"

    try:
        operation = client.delete_backup(name=name)
        print(f"Backup deletion initiated. Operation name: {operation.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete backup {backup_id} in project {project_id}: {error.message}",
            file=sys.stderr,
        )
        raise


# [END sqladmin_v1beta4_sqlbackupsservice_backup_delete]