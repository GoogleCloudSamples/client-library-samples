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

# [START alloydb_v1_alloydbadmin_promote_cluster]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def promote_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Promote a secondary AlloyDB cluster into a standalone primary cluster.

    Args:
        project_id: The Google Cloud project ID hosting the secondary AlloyDB cluster.
        location_id: The Google Cloud region where the secondary AlloyDB cluster is located.
        cluster_id: The identifier of the secondary AlloyDB cluster to promote.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    request = alloydb_v1.PromoteClusterRequest(name=name)

    try:
        operation = client.promote_cluster(request=request)
        response = operation.result()
        print(f"Cluster Type: {response.cluster_type.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Display Name: {response.display_name}")
        print(f"Resource ID: {response.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to promote cluster {cluster_id} in project {project_id} "
            f"location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_promote_cluster]