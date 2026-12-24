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

# [START container_v1beta1_clustermanager_master_update]
import sys

import google.api_core.exceptions
from google.cloud import container_v1beta1

client = container_v1beta1.ClusterManagerClient()


def update_master(project_id: str, location_id: str, cluster_id: str) -> None:
    """Updates the master version of a GKE cluster.

    Args:
        project_id: The Google Cloud project ID hosting the target GKE cluster.
        location_id: The Google Cloud region or zone where the cluster is located.
        cluster_id: The identifier of the GKE cluster to update.
    """
    master_version = "-"

    # Construct the fully qualified resource identifier for the cluster
    name = (
        f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    )

    request = container_v1beta1.UpdateMasterRequest(
        name=name,
        master_version=master_version,
    )

    try:
        operation = client.update_master(request=request)
        print(f"Update master operation initiated: {operation.name}")
        print(f"Current status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update cluster master for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END container_v1beta1_clustermanager_master_update]