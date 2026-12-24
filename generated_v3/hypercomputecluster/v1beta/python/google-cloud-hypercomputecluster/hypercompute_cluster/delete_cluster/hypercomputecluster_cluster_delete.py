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

# [START hypercomputecluster_v1beta_hypercomputecluster_cluster_delete]
import sys

import google.api_core.exceptions
from google.cloud import hypercomputecluster_v1beta

client = hypercomputecluster_v1beta.HypercomputeClusterClient(transport="rest")


def delete_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Deletes an existing Hypercompute Cluster.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        cluster_id: Caller-specified ID of the cluster to delete (for example, 'example-cluster-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    try:
        operation = client.delete_cluster(name=name)
        operation.result()
        print(f"Deleted cluster: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete cluster (project_id={project_id}, location_id={location_id}, cluster_id={cluster_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END hypercomputecluster_v1beta_hypercomputecluster_cluster_delete]