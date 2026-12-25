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

# [START container_v1beta1_clustermanager_cluster_update]
import sys
import time

import google.api_core.exceptions
from google.cloud import container_v1beta1

client = container_v1beta1.ClusterManagerClient()


def update_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Updates a cluster configuration.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud zone or region hosting the cluster (for example, 'us-central1' or 'us-central1-a').
        cluster_id: The identifier of the cluster to update.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    try:
        # Retrieve the existing cluster to obtain the current etag.
        cluster = client.get_cluster(
            request=container_v1beta1.GetClusterRequest(name=name)
        )

        update = container_v1beta1.ClusterUpdate(
            desired_cost_management_config=container_v1beta1.CostManagementConfig(
                enabled=True
            ),
            etag=cluster.etag,
        )

        operation = client.update_cluster(
            request=container_v1beta1.UpdateClusterRequest(
                name=name,
                update=update,
            )
        )
        operation_name = (
            operation.name
            if operation.name.startswith("projects/")
            else f"projects/{project_id}/locations/{location_id}/operations/{operation.name}"
        )

        # Poll the operation until it completes.
        while operation.status != container_v1beta1.Operation.Status.DONE:
            time.sleep(5)
            operation = client.get_operation(
                request=container_v1beta1.GetOperationRequest(name=operation_name)
            )

        if operation.error and operation.error.code != 0:
            raise RuntimeError(
                f"Operation {operation_name} failed: {operation.error.message}"
            )

        print(f"Cluster updated: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update cluster {cluster_id} in project={project_id}, location={location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END container_v1beta1_clustermanager_cluster_update]