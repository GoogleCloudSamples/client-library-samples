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

# [START dataproc_v1_clustercontroller_cluster_get]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def get_cluster(project_id: str, region: str, cluster_name: str) -> None:
    """Retrieves cluster details using Dataproc ClusterController.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        region: The Google Cloud region where the service is located (for example, 'us-central1')
        cluster_name: The name of the Dataproc cluster to retrieve.
    """
    client_options = (
        {"api_endpoint": f"{region}-dataproc.googleapis.com"}
        if region and region != "global"
        else None
    )
    client = dataproc_v1.ClusterControllerClient(client_options=client_options)

    request = dataproc_v1.GetClusterRequest(
        project_id=project_id,
        region=region,
        cluster_name=cluster_name,
    )

    try:
        response = client.get_cluster(request=request)
        print(f"Retrieved cluster: {response.cluster_name}")
        print(f"Cluster state: {response.status.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get cluster {cluster_name} in project {project_id}, region {region}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_clustercontroller_cluster_get]