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

# [START sqladmin_v1beta4_sqlinstancesservice_clone]
import sys
import time

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def clone(project: str, instance_id: str) -> None:
    """Clones a Cloud SQL instance and waits for the operation to complete.

    Args:
        project: The Google Cloud project ID of the source Cloud SQL instance.
        instance_id: The ID of the source Cloud SQL instance to clone.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")
    operations_client = sqladmin_v1beta4.SqlOperationsServiceClient(transport="rest")

    destination_instance_name = f"example-clone-{int(time.time())}"
    body = sqladmin_v1beta4.InstancesCloneRequest(
        clone_context=sqladmin_v1beta4.CloneContext(
            destination_instance_name=destination_instance_name,
        )
    )

    request = sqladmin_v1beta4.SqlInstancesCloneRequest(
        project=project,
        instance=instance_id,
        body=body,
    )

    try:
        operation = client.clone(request=request)
        print(f"Clone operation started: {operation.name}")

        # Poll the operation until the instance cloning process finishes.
        while operation.status != sqladmin_v1beta4.Operation.SqlOperationStatus.DONE:
            time.sleep(10)
            operation = operations_client.get(
                request=sqladmin_v1beta4.SqlOperationsGetRequest(
                    project=project,
                    operation=operation.name,
                )
            )

        if operation.error and operation.error.errors:
            errors = "; ".join(
                f"{err.code}: {err.message}" for err in operation.error.errors
            )
            print(
                f"error: failed to clone instance {instance_id} to {destination_instance_name} in project {project}: {errors}",
                file=sys.stderr,
            )
            raise RuntimeError(f"Clone operation failed: {errors}")

        print(f"Cloned Instance ID: {destination_instance_name}")
        print(f"Insert Time: {operation.insert_time}")
        print(f"Operation ID: {operation.name}")
        print(f"Operation Status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to clone instance {instance_id} to {destination_instance_name} in project {project}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_clone]