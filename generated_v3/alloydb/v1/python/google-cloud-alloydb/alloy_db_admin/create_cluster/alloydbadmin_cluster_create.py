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

# [START alloydb_v1_alloydbadmin_cluster_create]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def create_cluster(
    cluster_id: str, project_id: str, location_id: str, network_id: str
) -> None:
    """Creates a new AlloyDB cluster.

    Args:
        cluster_id: The identifier of the cluster to create.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region (for example, 'us-central1').
        network_id: The VPC network ID (for example, 'default').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    cluster = alloydb_v1.Cluster(
        network_config=alloydb_v1.Cluster.NetworkConfig(
            network=f"projects/{project_id}/global/networks/{network_id}"
        )
    )

    try:
        operation = client.create_cluster(
            parent=parent,
            cluster_id=cluster_id,
            cluster=cluster,
        )
        response = operation.result()
        print(f"Created cluster: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"State: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create cluster {cluster_id!r} in project {project_id!r} location {location_id!r} network {network_id!r}: {e}",
            file=sys.stderr,
        )
        raise


# [END alloydb_v1_alloydbadmin_cluster_create]