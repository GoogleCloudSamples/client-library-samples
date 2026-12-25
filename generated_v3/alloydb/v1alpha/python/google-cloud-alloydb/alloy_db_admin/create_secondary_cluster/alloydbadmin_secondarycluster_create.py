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

# [START alloydb_v1alpha_alloydbadmin_secondarycluster_create]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def create_secondary_cluster(
    cluster_id: str,
    project_id: str,
    location_id: str,
    primary_cluster_name: str,
) -> None:
    """Create a secondary cluster in AlloyDB for cross-region replication.

    Args:
        cluster_id: Identifier for the new secondary cluster.
        project_id: Google Cloud project ID where the secondary cluster is
          provisioned.
        location_id: Google Cloud region where the secondary cluster is
          provisioned (for example, 'us-central1').
        primary_cluster_name: Full resource name of the existing primary
          cluster, in the format
          'projects/{project}/locations/{location}/clusters/{cluster}'.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    cluster = alloydb_v1alpha.Cluster(
        secondary_config=alloydb_v1alpha.Cluster.SecondaryConfig(
            primary_cluster_name=primary_cluster_name
        )
    )

    try:
        operation = client.create_secondary_cluster(
            parent=parent,
            cluster_id=cluster_id,
            cluster=cluster,
        )
        response = operation.result()
        print(f"Created secondary cluster: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create secondary cluster {cluster_id} in "
            f"project={project_id}, location={location_id}, "
            f"primary_cluster_name={primary_cluster_name}: {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_secondarycluster_create]