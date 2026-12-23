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

# [START dataproc_v1_clustercontroller_cluster_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def delete_cluster(project_id: str, region: str, cluster_name: str) -> None:
    """Deletes a Dataproc cluster in the specified project and region.

    Args:
        project_id: The Google Cloud project ID that the cluster belongs to.
        region: The Dataproc region in which the cluster resides (for example, 'us-central1').
        cluster_name: The name of the Dataproc cluster to delete. Must be unique within the project and start with a lowercase letter, containing up to 51 lowercase letters, numbers, and hyphens.
    """
    api_endpoint = (
        "dataproc.googleapis.com:443"
        if region == "global"
        else f"{region}-dataproc.googleapis.com:443"
    )
    client = dataproc_v1.ClusterControllerClient(
        client_options={"api_endpoint": api_endpoint}
    )

    try:
        request = dataproc_v1.DeleteClusterRequest(
            project_id=project_id,
            region=region,
            cluster_name=cluster_name,
        )

        operation = client.delete_cluster(request=request)
        operation.result()

        print(f"Cluster '{cluster_name}' deleted successfully.")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete cluster '{cluster_name}' in project '{project_id}' region '{region}': {e}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_clustercontroller_cluster_delete]