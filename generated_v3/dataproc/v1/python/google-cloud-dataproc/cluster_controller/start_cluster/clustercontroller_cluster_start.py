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

# [START dataproc_v1_clustercontroller_start_cluster]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def start_cluster(project_id: str, region: str, cluster_id: str) -> None:
    """Starts a stopped Dataproc cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        region: The Google Cloud region where the service is located (for example, 'us-central1').
        cluster_id: The ID of the Dataproc cluster to start (for example, 'example-cluster'). Must match the name of an existing stopped cluster.
    """
    try:
        # Dataproc requires a regional endpoint for regional resources.
        cluster_client = dataproc_v1.ClusterControllerClient(
            client_options={"api_endpoint": f"{region}-dataproc.googleapis.com:443"}
        )

        request = dataproc_v1.StartClusterRequest(
            project_id=project_id,
            region=region,
            cluster_name=cluster_id,
        )

        operation = cluster_client.start_cluster(request=request)
        response = operation.result()

        print(f"Cluster started: {response.cluster_name}")
        print(f"Cluster UUID: {response.cluster_uuid}")
        print(f"Status: {response.status.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to start cluster {cluster_id} in {project_id}/{region}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_clustercontroller_start_cluster]