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

# [START alloydb_v1beta_alloydbadmin_cluster_get]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def get_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Retrieve an AlloyDB cluster.

    Args:
        project_id: The Google Cloud project ID hosting the AlloyDB cluster.
        location_id: The Google Cloud region where the cluster is located (for
          example, 'us-central1').
        cluster_id: The identifier of the AlloyDB cluster to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    try:
        response = client.get_cluster(name=name)
        print(f"Cluster name: {response.name}")
        print(f"Cluster state: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to get AlloyDB cluster {cluster_id} in "
            f"project {project_id} location {location_id}: {err}",
            file=sys.stderr,
        )
        raise


# [END alloydb_v1beta_alloydbadmin_cluster_get]