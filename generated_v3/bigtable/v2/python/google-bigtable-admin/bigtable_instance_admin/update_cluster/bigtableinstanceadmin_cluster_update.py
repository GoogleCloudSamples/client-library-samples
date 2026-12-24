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

# [START bigtable_v2_bigtableinstanceadmin_cluster_update]
import sys

import google.api_core.exceptions
from google.cloud import bigtable_admin_v2


def update_cluster(project_id: str, instance_id: str, cluster_id: str) -> None:
    """Update a Bigtable cluster's node count.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The ID of the Bigtable instance containing the cluster.
        cluster_id: The ID of the Bigtable cluster to update.
    """
    client = bigtable_admin_v2.BigtableInstanceAdminClient()

    try:
        cluster_name = client.cluster_path(project_id, instance_id, cluster_id)
        cluster = client.get_cluster(name=cluster_name)
        cluster.serve_nodes = 3
        # Clear the output-only state field before calling UpdateCluster.
        cluster.state = bigtable_admin_v2.Cluster.State.STATE_NOT_KNOWN

        operation = client.update_cluster(cluster)
        response = operation.result()

        print(f"Updated cluster: {response.name}")
        print(f"Current node count: {response.serve_nodes}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateCluster request failed for cluster {cluster_id} in"
            f" instance {instance_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END bigtable_v2_bigtableinstanceadmin_cluster_update]