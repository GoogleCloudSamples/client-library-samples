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

# [START sqladmin_v1beta4_sqlinstancesservice_update]
import sys
import time

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def update(project_id: str, instance_id: str) -> None:
    """Updates a Cloud SQL instance by adding a user label.

    Args:
        project_id: The ID of the Google Cloud project that contains the Cloud SQL instance.
        instance_id: The Cloud SQL instance ID, excluding the project ID.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")
    operations_client = sqladmin_v1beta4.SqlOperationsServiceClient(transport="rest")
    project_name = project_id

    try:
        # Retrieve the current instance settings to preserve required fields such as settings_version.
        body = client.get(
            request=sqladmin_v1beta4.SqlInstancesGetRequest(
                project=project_name,
                instance=instance_id,
            )
        )
        body.settings.user_labels["env"] = "example"

        operation = client.update(
            request=sqladmin_v1beta4.SqlInstancesUpdateRequest(
                project=project_name,
                instance=instance_id,
                body=body,
            )
        )

        # Wait for the long-running operation to complete.
        while operation.status != sqladmin_v1beta4.Operation.SqlOperationStatus.DONE:
            time.sleep(2)
            operation = operations_client.get(
                request=sqladmin_v1beta4.SqlOperationsGetRequest(
                    project=project_name,
                    operation=operation.name,
                )
            )

        if operation.error and operation.error.errors:
            raise RuntimeError(
                f"Operation {operation.name} failed: {operation.error.errors}"
            )

        print(f"Cloud SQL instance {instance_id} updated successfully.")
        print(f"Operation: {operation.name}")
        print(f"Status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update Cloud SQL instance {instance_id} in project {project_name}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_update]