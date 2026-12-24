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

# [START container_v1_clustermanager_cluster_delete]
import sys

import google.api_core.exceptions
from google.cloud import container_v1

client = container_v1.ClusterManagerClient()


def delete_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Deletes a cluster in Google Kubernetes Engine.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or zone hosting the cluster.
        cluster_id: The caller-chosen identifier of the cluster to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    try:
        operation = client.delete_cluster(name=name)
        print(f"Cluster deletion initiated. Operation ID: {operation.name}")
        print(f"Operation status: {operation.status}")
    except google.api_core.exceptions.NotFound:
        print(
            f"error: cluster not found for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete cluster for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}: {error.message}",
            file=sys.stderr,
        )
        raise


# [END container_v1_clustermanager_cluster_delete]