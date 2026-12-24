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

# [START sqladmin_reset_ssl_config]
import sys
import time

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def reset_ssl_config(project: str, instance_id: str) -> None:
    """Resets the SSL configuration for a Cloud SQL instance.

    Args:
        project: Google Cloud project ID.
        instance_id: Cloud SQL instance ID.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")
    operations_client = sqladmin_v1beta4.SqlOperationsServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlInstancesResetSslConfigRequest(
        project=project,
        instance=instance_id,
    )

    try:
        operation = client.reset_ssl_config(request=request)

        # Cloud SQL operations are asynchronous; poll until the operation completes.
        while operation.status != sqladmin_v1beta4.Operation.SqlOperationStatus.DONE:
            time.sleep(2)
            operation_request = sqladmin_v1beta4.SqlOperationsGetRequest(
                project=project,
                operation=operation.name,
            )
            operation = operations_client.get(request=operation_request)

        if operation.error and operation.error.errors:
            print(
                f"error: ResetSslConfig failed for project={project} instance_id={instance_id}: {operation.error}",
                file=sys.stderr,
            )
            raise RuntimeError(f"Operation failed: {operation.error}")

        print(f"Instance ID: {instance_id}")
        print(f"Operation Name: {operation.name}")
        print(f"Operation Status: {operation.status.name}")
        print(f"Operation Type: {operation.operation_type.name}")

    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: ResetSslConfig failed for project={project} instance_id={instance_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_reset_ssl_config]