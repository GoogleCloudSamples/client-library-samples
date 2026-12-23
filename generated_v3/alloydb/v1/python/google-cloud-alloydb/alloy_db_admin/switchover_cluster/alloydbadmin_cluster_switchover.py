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

# [START alloydb_v1_alloydbadmin_switchover_cluster]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def switchover_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Switch over a secondary AlloyDB cluster to become the primary cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the secondary cluster is located (for example, `us-central1`).
        cluster_id: The ID of the secondary AlloyDB cluster to promote to primary.
    """
    name = client.cluster_path(project_id, location_id, cluster_id)

    request = alloydb_v1.SwitchoverClusterRequest(
        name=name,
    )

    try:
        operation = client.switchover_cluster(request=request)
        response = operation.result()
        print(f"Switched over cluster: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: switchover_cluster failed for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_switchover_cluster]