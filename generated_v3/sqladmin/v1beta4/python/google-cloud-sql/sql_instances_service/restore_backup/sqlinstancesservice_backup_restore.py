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

# [START sqladmin_v1beta4_sqlinstancesservice_restore_backup]
import sys
import time

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def restore_backup(project_id: str, instance_id: str, backup_id: str) -> None:
    """Restores a Cloud SQL instance from an existing backup.

    Args:
        project_id: Google Cloud project ID hosting the target Cloud SQL instance.
        instance_id: ID of the target Cloud SQL instance to restore.
        backup_id: ID of the backup to restore from.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")
    operations_client = sqladmin_v1beta4.SqlOperationsServiceClient(transport="rest")

    body = sqladmin_v1beta4.InstancesRestoreBackupRequest(
        backup=f"projects/{project_id}/backups/{backup_id}",
    )

    try:
        operation = client.restore_backup(
            request={
                "project": project_id,
                "instance": instance_id,
                "body": body,
            }
        )
        while operation.status != sqladmin_v1beta4.Operation.SqlOperationStatus.DONE:
            time.sleep(5)
            operation = operations_client.get(
                request={
                    "project": project_id,
                    "operation": operation.name,
                }
            )

        if operation.error and operation.error.errors:
            details = "; ".join(err.message for err in operation.error.errors)
            print(
                f"error: restore backup operation {operation.name} failed for instance {instance_id} in project {project_id}: {details}",
                file=sys.stderr,
            )
            raise RuntimeError(f"Restore backup operation failed: {details}")

        print(f"Instance ID: {instance_id}")
        print(f"Operation Name: {operation.name}")
        print(f"Operation Status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to restore backup {backup_id} for instance {instance_id} in project {project_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_restore_backup]