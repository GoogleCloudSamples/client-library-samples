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

# [START alloydb_v1alpha_alloydbadmin_promote_cluster]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def promote_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Promotes a secondary AlloyDB cluster to a primary cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the AlloyDB cluster.
        cluster_id: The ID of the secondary AlloyDB cluster to promote.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    request = alloydb_v1alpha.PromoteClusterRequest(
        name=name,
    )

    try:
        operation = client.promote_cluster(request=request)
        print("Waiting for cluster promotion operation to complete...")
        response = operation.result()
        print(f"Cluster promoted: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Cluster Type: {response.cluster_type.name}")
        print(f"State: {response.state.name}")
        print(f"UID: {response.uid}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to promote cluster {cluster_id} in project {project_id} "
            f"and location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_promote_cluster]