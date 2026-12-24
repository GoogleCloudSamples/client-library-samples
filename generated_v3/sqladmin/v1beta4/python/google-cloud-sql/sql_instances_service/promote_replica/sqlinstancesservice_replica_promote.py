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

# [START sql_instances_promote_replica]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def promote_replica(project: str, instance_id: str) -> None:
    """Promotes a Cloud SQL read replica to an independent primary instance.

    Args:
        project: The Google Cloud project ID containing the target read replica instance.
        instance_id: The instance ID of an existing Cloud SQL read replica.
    """
    client = sqladmin_v1beta4.SqlInstancesServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlInstancesPromoteReplicaRequest(
        project=project,
        instance=instance_id,
    )

    try:
        operation = client.promote_replica(request=request)
        print(f"Operation name: {operation.name}")
        print(f"Operation status: {operation.status.name}")
        print(f"Target instance: {operation.target_id}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to promote replica {instance_id} in {project}: {error}",
            file=sys.stderr,
        )
        raise
# [END sql_instances_promote_replica]