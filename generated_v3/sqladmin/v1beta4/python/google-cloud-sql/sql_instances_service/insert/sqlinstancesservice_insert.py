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

# [START sql_instances_insert]
import sys
import time

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def insert(project_id: str, instance_id: str) -> None:
    """Creates a new Cloud SQL instance in the specified project.

    Args:
        project_id: The Google Cloud project ID to which the instance belongs.
        instance_id: The identifier for the new Cloud SQL instance.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    body = sqladmin_v1beta4.DatabaseInstance(
        name=instance_id,
        region="us-central1",
        database_version=sqladmin_v1beta4.SqlDatabaseVersion.POSTGRES_15,
        settings=sqladmin_v1beta4.Settings(
            tier="db-custom-1-3840",
        ),
    )

    try:
        operation = client.insert(
            request={"project": project_id, "body": body}
        )

        operations_client = sqladmin_v1beta4.SqlOperationsServiceClient(transport="rest")
        while operation.status != sqladmin_v1beta4.Operation.SqlOperationStatus.DONE:
            time.sleep(5)
            operation = operations_client.get(
                request={
                    "project": project_id,
                    "operation": operation.name,
                }
            )

        if operation.error and operation.error.errors:
            print(
                f"error: failed to create Cloud SQL instance {instance_id} in project {project_id}: {operation.error.errors}",
                file=sys.stderr,
            )
            raise RuntimeError(
                f"Cloud SQL instance creation failed: {operation.error.errors}"
            )

        print(f"Created Cloud SQL instance: {instance_id}")
        print(f"Database Version: {body.database_version.name}")
        print(f"Region: {body.region}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create Cloud SQL instance {instance_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END sql_instances_insert]