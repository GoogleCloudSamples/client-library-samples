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

# [START container_v1_clustermanager_cluster_update]
import sys

import google.api_core.exceptions
from google.cloud import container_v1

client = container_v1.ClusterManagerClient()


def update_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Updates settings for an existing Google Kubernetes Engine cluster.

    Args:
        project_id: The Google Cloud project ID hosting the GKE cluster.
        location_id: The Google Cloud region or zone where the cluster is located.
        cluster_id: The name of the GKE cluster to update.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    update = container_v1.ClusterUpdate(
        desired_monitoring_service="monitoring.googleapis.com/kubernetes"
    )

    try:
        operation = client.update_cluster(name=name, update=update)
        print(f"Update cluster operation started: {operation.name}")
        print(f"Operation status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update cluster {cluster_id} in {project_id}/{location_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END container_v1_clustermanager_cluster_update]