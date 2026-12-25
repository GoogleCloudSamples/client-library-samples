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

# [START sqladmin_v1beta4_sqlinstancesservice_stop_replica]
import sys
import time

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def stop_replica(project_id: str, instance_id: str) -> None:
    """Stops replication on a Cloud SQL read replica instance.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The Cloud SQL read replica instance name.
    """
    try:
        client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")
        operations_client = sqladmin_v1beta4.SqlOperationsServiceClient(
            transport="rest"
        )

        request = sqladmin_v1beta4.SqlInstancesStopReplicaRequest(
            {"project": project_id, "instance": instance_id}
        )
        operation = client.stop_replica(request=request)

        # StopReplica returns a Cloud SQL Operation; poll until it completes.
        while operation.status != sqladmin_v1beta4.Operation.SqlOperationStatus.DONE:
            time.sleep(5)
            ops_request = sqladmin_v1beta4.SqlOperationsGetRequest(
                {"project": project_id, "operation": operation.name}
            )
            operation = operations_client.get(request=ops_request)

        if operation.error and operation.error.errors:
            raise RuntimeError(
                f"Stop replica operation failed: {operation.error.errors[0].message}"
            )

        print(f"Operation Name: {operation.name}")
        print(f"Operation Type: {operation.operation_type.name}")
        print(f"Status: {operation.status.name}")
        print(f"Target Instance: {operation.target_id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to stop replica for project_id={project_id} instance_id={instance_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlinstancesservice_stop_replica]