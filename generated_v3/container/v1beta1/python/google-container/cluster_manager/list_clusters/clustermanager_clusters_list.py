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

# [START container_v1beta1_clustermanager_clusters_list]
import sys

import google.api_core.exceptions
from google.cloud import container_v1beta1

client = container_v1beta1.ClusterManagerClient()


def list_clusters(project_id: str, location_id: str) -> None:
    """Lists clusters in the specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region, zone, or '-' to list clusters across all locations.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    request = container_v1beta1.ListClustersRequest(parent=parent)

    try:
        response = client.list_clusters(request=request)
        for cluster in response.clusters:
            print(f"Cluster: {cluster.name}")
            print(f"Location: {cluster.location}")
            print(f"Status: {cluster.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list clusters for project={project_id} location={location_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END container_v1beta1_clustermanager_clusters_list]