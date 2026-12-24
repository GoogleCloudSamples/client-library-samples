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

# [START dataproc_v1_clustercontroller_clusters_list]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def list_clusters(project_id: str, region: str) -> None:
    """Lists Dataproc clusters in a project and region.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        region: The Google Cloud region where the service is located (for example, 'us-central1').
    """
    try:
        endpoint = (
            f"{region}-dataproc.googleapis.com:443"
            if region and region != "global"
            else "dataproc.googleapis.com:443"
        )
        client = dataproc_v1.ClusterControllerClient(
            client_options={"api_endpoint": endpoint}
        )

        request = dataproc_v1.ListClustersRequest(
            project_id=project_id,
            region=region,
        )

        page_result = client.list_clusters(request=request)
        clusters = list(page_result)

        if not clusters:
            print(f"No clusters found in project {project_id}, region {region}.")
        else:
            for cluster in clusters:
                print(f"Cluster name: {cluster.cluster_name}")
                print(f"Cluster UUID: {cluster.cluster_uuid}")
                print(f"Status: {cluster.status.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list clusters in project={project_id} region={region}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_clustercontroller_clusters_list]