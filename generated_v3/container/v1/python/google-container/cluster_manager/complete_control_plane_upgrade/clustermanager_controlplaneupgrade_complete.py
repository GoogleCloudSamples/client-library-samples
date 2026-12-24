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

# [START container_v1_clustermanager_complete_control_plane_upgrade]
import sys

import google.api_core.exceptions
from google.cloud import container_v1

client = container_v1.ClusterManagerClient()


def complete_control_plane_upgrade(project_id: str, location_id: str, cluster_id: str) -> None:
    """Complete a rollback-safe control plane upgrade for a GKE cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or zone for the cluster (for example, 'us-central1' or 'us-central1-a').
        cluster_id: The caller-chosen name or ID of the existing GKE cluster undergoing a control plane upgrade (for example, 'example-cluster-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    request = container_v1.CompleteControlPlaneUpgradeRequest(name=name)

    try:
        # Completes the control plane upgrade on the specified cluster.
        operation = client.complete_control_plane_upgrade(request=request)
        print(f"Operation ID: {operation.name}")
        print(f"Operation Status: {operation.status.name}")
        print(f"Target Link: {operation.target_link}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to complete control plane upgrade for project_id={project_id} "
            f"location_id={location_id} cluster_id={cluster_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END container_v1_clustermanager_complete_control_plane_upgrade]