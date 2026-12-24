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

# [START sql_instances_start_replica]
import sys
import time

from google.api_core.exceptions import GoogleAPICallError
from google.cloud import sqladmin_v1beta4


def start_replica(project_id: str, instance_id: str) -> None:
    """Starts replication for a Cloud SQL read replica.

    Args:
        project_id: Google Cloud project ID containing the read replica instance.
        instance_id: Cloud SQL read replica instance name.
    """
    try:
        client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")
        operations_client = sqladmin_v1beta4.SqlOperationsServiceClient(transport="rest")

        operation = client.start_replica(
            request={"project": project_id, "instance": instance_id},
        )
        print(f"Replica start initiated. Operation name: {operation.name}")

        # Poll the operation until completion
        while operation.status != sqladmin_v1beta4.Operation.SqlOperationStatus.DONE:
            time.sleep(5)
            operation = operations_client.get(
                request={"project": project_id, "operation": operation.name},
            )

        if operation.error and operation.error.errors:
            print(
                f"error: start_replica operation failed for project_id={project_id} instance_id={instance_id}: {operation.error}",
                file=sys.stderr,
            )
            raise RuntimeError(f"Operation completed with error: {operation.error}")
        print(f"Replication started for replica instance: {instance_id}")

    except GoogleAPICallError as e:
        print(
            f"error: start_replica failed for project_id={project_id} instance_id={instance_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END sql_instances_start_replica]