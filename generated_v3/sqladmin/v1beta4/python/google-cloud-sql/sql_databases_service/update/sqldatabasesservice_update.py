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

# [START sqladmin_v1beta4_sqldatabasesservice_update]
import sys
import time

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def update(project_id: str, instance_id: str, database_id: str) -> None:
    """Updates a Cloud SQL database.

    Args:
        project_id: Google Cloud project ID.
        instance_id: Cloud SQL instance ID.
        database_id: Name of the database to update.
    """
    client = sqladmin_v1beta4.SqlDatabasesServiceClient(transport="rest")
    project_ref = project_id

    try:
        # Retrieve the existing database resource
        database_resource = client.get(
            request=sqladmin_v1beta4.SqlDatabasesGetRequest(
                project=project_ref,
                instance=instance_id,
                database=database_id,
            )
        )

        # Modify database configuration attributes while preserving the existing etag
        database_resource.charset = "utf8mb4"
        database_resource.collation = "utf8mb4_unicode_ci"

        # Submit the database update request
        operation = client.update(
            request=sqladmin_v1beta4.SqlDatabasesUpdateRequest(
                project=project_ref,
                instance=instance_id,
                database=database_id,
                body=database_resource,
            )
        )

        # Poll the Cloud SQL operation until completion
        operations_client = sqladmin_v1beta4.SqlOperationsServiceClient(transport="rest")
        while operation.status != sqladmin_v1beta4.Operation.SqlOperationStatus.DONE:
            time.sleep(1)
            operation = operations_client.get(
                request=sqladmin_v1beta4.SqlOperationsGetRequest(
                    project=project_ref,
                    operation=operation.name,
                )
            )

        print(f"Database updated: {database_id}")
        print(f"Charset: {database_resource.charset}")
        print(f"Collation: {database_resource.collation}")
        print(f"Operation status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update database {database_id} in instance {instance_id} (project {project_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqldatabasesservice_update]