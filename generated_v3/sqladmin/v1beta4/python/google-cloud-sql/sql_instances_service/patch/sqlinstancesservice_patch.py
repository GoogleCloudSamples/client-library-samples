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

# [START sqladmin_v1beta4_sqlinstancesservice_patch]
import sys
import time

from google.api_core import exceptions
from google.cloud import sqladmin_v1beta4


def patch(project_id: str, instance_id: str) -> None:
    """Updates the settings of a Cloud SQL instance using patch semantics.

    Args:
        project_id: The Google Cloud project ID containing the instance.
        instance_id: The Cloud SQL instance ID.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")
    operations_client = sqladmin_v1beta4.SqlOperationsServiceClient(transport="rest")

    proj = project_id
    settings = sqladmin_v1beta4.Settings(user_labels={"env": "staging"})
    database_instance = sqladmin_v1beta4.DatabaseInstance(settings=settings)

    try:
        operation = client.patch(
            request=sqladmin_v1beta4.SqlInstancesPatchRequest(
                project=proj,
                instance=instance_id,
                body=database_instance,
            )
        )

        while operation.status != sqladmin_v1beta4.Operation.SqlOperationStatus.DONE:
            time.sleep(2)
            operation = operations_client.get(
                request=sqladmin_v1beta4.SqlOperationsGetRequest(
                    project=proj,
                    operation=operation.name,
                )
            )

        print(f"Instance ID: {operation.target_id}")
        print(f"Operation Name: {operation.name}")
        print(f"Insert Time: {operation.insert_time}")
        print(f"Operation Type: {operation.operation_type.name}")
        print(f"Status: {operation.status.name}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to patch Cloud SQL instance '{instance_id}' in project '{project_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_patch]