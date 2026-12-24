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

# [START sqladmin_v1beta4_sqlinstancesservice_reencrypt]
import sys
import time

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def reencrypt(project_id: str, instance_id: str) -> None:
    """Re-encrypts a CMEK Cloud SQL instance with the primary KMS key version.

    Args:
        project_id: Google Cloud project ID that owns the Cloud SQL instance.
        instance_id: Cloud SQL instance ID to re-encrypt.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")
    operations_client = sqladmin_v1beta4.SqlOperationsServiceClient(transport="rest")

    body = sqladmin_v1beta4.InstancesReencryptRequest()

    try:
        operation = client.reencrypt(
            request={
                "project": project_id,
                "instance": instance_id,
                "body": body,
            }
        )

        while operation.status != sqladmin_v1beta4.Operation.SqlOperationStatus.DONE:
            time.sleep(10)
            operation = operations_client.get(
                request={
                    "project": project_id,
                    "operation": operation.name,
                }
            )

        if operation.error and operation.error.errors:
            print(
                f"error: reencrypt failed for project_id={project_id} instance_id={instance_id} "
                f"operation={operation.name}: {operation.error}",
                file=sys.stderr,
            )
            raise RuntimeError(f"Re-encryption operation failed: {operation.error}")

        print(f"Operation ID: {operation.name}")
        if operation.insert_time:
            print(f"Creation Date: {operation.insert_time.isoformat()}")
        print(f"Instance ID: {instance_id}")
        print(f"Operation Type: {operation.operation_type.name}")
        print(f"Status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: reencrypt API call failed for project_id={project_id} "
            f"instance_id={instance_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_reencrypt]