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

# [START alloydb_v1_alloydbadmin_secondarycluster_create]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def create_secondary_cluster(
    cluster_id: str, project_id: str, location_id: str, primary_cluster_id: str
) -> None:
    """Creates a secondary AlloyDB cluster replicated from a primary cluster.

    Args:
        cluster_id: The user-provided ID of the secondary cluster to create.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) where the secondary
          cluster is created.
        primary_cluster_id: The ID or full resource name of the primary AlloyDB
          cluster to replicate from.
    """
    primary_cluster_name = (
        primary_cluster_id
        if "/" in primary_cluster_id
        else f"projects/{project_id}/locations/example-primary-region/clusters/{primary_cluster_id}"
    )

    parent = f"projects/{project_id}/locations/{location_id}"
    cluster = alloydb_v1.Cluster(
        network_config=alloydb_v1.Cluster.NetworkConfig(
            network=f"projects/{project_id}/global/networks/default"
        ),
        secondary_config=alloydb_v1.Cluster.SecondaryConfig(
            primary_cluster_name=primary_cluster_name
        ),
    )

    try:
        operation = client.create_secondary_cluster(
            parent=parent,
            cluster=cluster,
            cluster_id=cluster_id,
        )
        print("Waiting for operation to complete...")
        response = operation.result()
        print(f"Created secondary cluster: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create secondary cluster '{cluster_id}' in project '{project_id}', location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise


# [END alloydb_v1_alloydbadmin_secondarycluster_create]