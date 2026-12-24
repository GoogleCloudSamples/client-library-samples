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

# [START alloydb_v1alpha_alloydbadmin_switchover_cluster]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def switchover_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Promotes a secondary cluster to primary using the switchover operation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the secondary cluster.
        cluster_id: The ID of the secondary cluster to switch over to primary.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    try:
        # SwitchoverCluster is a long-running operation; wait for execution to complete.
        operation = client.switchover_cluster(name=name)
        response = operation.result()
        print(f"Switched over cluster: {response.name}")
        print(f"Cluster Type: {response.cluster_type.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to switch over cluster {cluster_id} in "
            f"project {project_id}, location {location_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_switchover_cluster]