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

# [START dataproc_v1_clustercontroller_diagnose_cluster]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def diagnose_cluster(project_id: str, region: str, cluster_name: str) -> None:
    """Diagnose a Dataproc cluster and print the diagnostic output URI.

    Args:
        project_id: The ID of the Google Cloud Platform project that the cluster belongs to.
        region: The Dataproc region in which to handle the request (for example, 'us-central1').
        cluster_name: The name of the Dataproc cluster to diagnose. Caller-chosen at cluster creation.
    """
    # Dataproc requires the regional API endpoint.
    client = dataproc_v1.ClusterControllerClient(
        client_options={"api_endpoint": f"{region}-dataproc.googleapis.com:443"}
    )

    request = dataproc_v1.DiagnoseClusterRequest(
        project_id=project_id,
        region=region,
        cluster_name=cluster_name,
    )

    try:
        operation = client.diagnose_cluster(request=request)
        print(f"Waiting for diagnostic operation {operation.operation.name} to complete...")
        response = operation.result()
        print(f"Diagnosis completed successfully. Output URI: {response.output_uri}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to diagnose cluster '{cluster_name}' in project '{project_id}' region '{region}': {error}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_clustercontroller_diagnose_cluster]