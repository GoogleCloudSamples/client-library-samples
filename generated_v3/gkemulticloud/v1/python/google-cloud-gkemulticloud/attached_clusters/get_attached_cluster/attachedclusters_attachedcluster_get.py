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

# [START gkemulticloud_v1_attachedclusters_attachedcluster_get]
import sys

import google.api_core.exceptions
from google.cloud import gke_multicloud_v1


def get_attached_cluster(
    project_id: str, location_id: str, attached_cluster_id: str
) -> None:
    """Retrieves details of an attached cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the cluster is located (for example, 'us-west1').
        attached_cluster_id: The identifier of the attached cluster (for example, 'example-cluster-id').
    """
    client = gke_multicloud_v1.AttachedClustersClient(
        client_options={"api_endpoint": f"{location_id}-gkemulticloud.googleapis.com"}
    )

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"attachedClusters/{attached_cluster_id}"
    )

    request = gke_multicloud_v1.GetAttachedClusterRequest(name=name)

    try:
        response = client.get_attached_cluster(request=request)
        print(f"Cluster name: {response.name}")
        print(f"Cluster create time: {response.create_time}")
        print(f"Cluster platform version: {response.platform_version}")
        print(f"Cluster state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve attached cluster "
            f"(project_id={project_id}, location_id={location_id}, "
            f"attached_cluster_id={attached_cluster_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END gkemulticloud_v1_attachedclusters_attachedcluster_get]