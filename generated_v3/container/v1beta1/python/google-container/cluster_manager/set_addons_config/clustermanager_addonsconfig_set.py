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

# [START container_v1beta1_clustermanager_set_addons_config]
import sys
import time

import google.api_core.exceptions
from google.cloud import container_v1beta1

client = container_v1beta1.ClusterManagerClient()


def set_addons_config(project_id: str, location_id: str, cluster_id: str) -> None:
    """Updates the addons configuration for an existing cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region or zone) where the cluster resides.
        cluster_id: The name or ID of the cluster.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    try:
        # Retrieve the existing cluster configuration to preserve settings
        cluster = client.get_cluster(
            request=container_v1beta1.GetClusterRequest(name=name)
        )

        addons_config = cluster.addons_config
        addons_config.dns_cache_config.enabled = True

        operation = client.set_addons_config(
            request=container_v1beta1.SetAddonsConfigRequest(
                name=name,
                addons_config=addons_config,
            )
        )
        print(f"Initiated addon update operation: {operation.name}")

        operation_name = (
            operation.name
            if operation.name.startswith("projects/")
            else f"projects/{project_id}/locations/{location_id}/operations/{operation.name}"
        )

        # Poll the operation until completion
        while operation.status != container_v1beta1.Operation.Status.DONE:
            time.sleep(5)
            operation = client.get_operation(
                request=container_v1beta1.GetOperationRequest(name=operation_name)
            )

        print(f"Addons configuration updated successfully for cluster: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to set addons config for project={project_id} "
            f"location={location_id} cluster={cluster_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END container_v1beta1_clustermanager_set_addons_config]