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

# [START container_v1_clustermanager_complete_ip_rotation]
import sys

import google.api_core.exceptions
from google.cloud import container_v1

client = container_v1.ClusterManagerClient()


def complete_ip_rotation(project_id: str, location_id: str, cluster_id: str) -> None:
    """Completes an in-progress IP rotation on a GKE cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or zone of the cluster.
        cluster_id: The identifier of the cluster on which to complete IP rotation.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    try:
        operation = client.complete_ip_rotation(name=name)
        print(f"IP rotation completion started. Operation name: {operation.name}")
        print(f"Operation status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to complete IP rotation for cluster {cluster_id} "
            f"in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END container_v1_clustermanager_complete_ip_rotation]