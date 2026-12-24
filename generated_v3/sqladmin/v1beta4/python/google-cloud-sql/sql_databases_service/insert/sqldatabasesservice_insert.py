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

# [START sqladmin_v1beta4_sqldatabasesservice_insert]
import sys
import time

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def insert(project_id: str, instance_id: str) -> None:
    """Create a new database inside a Cloud SQL instance.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The Cloud SQL instance ID.
    """
    client = sqladmin_v1beta4.SqlDatabasesServiceClient(transport="rest")
    gcp_project_id = project_id

    database = sqladmin_v1beta4.Database(
        project=gcp_project_id,
        instance=instance_id,
        name="example-database",
    )

    try:
        request = sqladmin_v1beta4.SqlDatabasesInsertRequest(
            project=gcp_project_id,
            instance=instance_id,
            body=database,
        )
        operation = client.insert(request=request)

        operations_client = sqladmin_v1beta4.SqlOperationsServiceClient(transport="rest")
        while operation.status != sqladmin_v1beta4.Operation.SqlOperationStatus.DONE:
            time.sleep(2)
            op_request = sqladmin_v1beta4.SqlOperationsGetRequest(
                project=gcp_project_id,
                operation=operation.name,
            )
            operation = operations_client.get(request=op_request)

        if operation.error and operation.error.errors:
            print(
                f"error: failed to insert database {database.name} in instance {instance_id} "
                f"(project {project_id}): {operation.error}",
                file=sys.stderr,
            )
            raise RuntimeError(f"Database creation failed: {operation.error}")

        print(f"Database ID: {database.name}")
        print(f"Instance: {instance_id}")
        print(f"Operation: {operation.name}")
        print(f"Status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to insert database {database.name} in instance {instance_id} "
            f"(project {project_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqldatabasesservice_insert]