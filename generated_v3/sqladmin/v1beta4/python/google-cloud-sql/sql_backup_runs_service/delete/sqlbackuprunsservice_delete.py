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

# [START sqladmin_v1beta4_sql_backup_runs_service_delete]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def delete(project_id: str, instance_id: str, backup_run_id: int) -> None:
    """Deletes an on-demand backup run from a Cloud SQL instance."""
    client = sqladmin_v1beta4.SqlBackupRunsServiceClient(transport="rest")

    proj = project_id
    request = sqladmin_v1beta4.SqlBackupRunsDeleteRequest(
        project=proj,
        instance=instance_id,
        id=backup_run_id,
    )

    try:
        operation = client.delete(request=request)
        print(f"Backup deletion operation name: {operation.name}")
        print(f"Operation status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete backup run {backup_run_id} for instance {instance_id} in project {project_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sql_backup_runs_service_delete]