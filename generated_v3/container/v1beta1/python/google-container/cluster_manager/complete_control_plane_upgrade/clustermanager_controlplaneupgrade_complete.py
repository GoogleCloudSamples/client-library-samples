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

# [START container_v1beta1_clustermanager_complete_control_plane_upgrade]
import sys

import google.api_core.exceptions
from google.cloud import container_v1beta1

client = container_v1beta1.ClusterManagerClient()


def complete_control_plane_upgrade(project_id: str, location_id: str, cluster_id: str) -> None:
    """Completes a two-step control plane upgrade on a cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or zone of the cluster (for example, 'us-central1').
        cluster_id: The name of the cluster (for example, 'example-cluster').
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    request = container_v1beta1.CompleteControlPlaneUpgradeRequest(name=name)

    try:
        response = client.complete_control_plane_upgrade(request=request)
        print(f"Upgrade completion operation started: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to complete control plane upgrade for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END container_v1beta1_clustermanager_complete_control_plane_upgrade]