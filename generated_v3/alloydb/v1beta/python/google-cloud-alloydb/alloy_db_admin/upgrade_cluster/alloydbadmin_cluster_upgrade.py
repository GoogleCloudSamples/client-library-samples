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

# [START alloydb_v1beta_alloydbadmin_upgrade_cluster]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def upgrade_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Upgrades an AlloyDB cluster to a newer database version.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster is located (for example, 'us-central1').
        cluster_id: The ID of the existing AlloyDB cluster to upgrade.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    version = alloydb_v1beta.DatabaseVersion.POSTGRES_15

    request = alloydb_v1beta.UpgradeClusterRequest(
        name=name,
        version=version,
    )

    try:
        operation = client.upgrade_cluster(request=request)
        print(f"Cluster: {name}")
        print(f"Operation: {operation.operation.name}")
        print(f"Target version: {version.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to upgrade cluster project_id={project_id} location_id={location_id} cluster_id={cluster_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_upgrade_cluster]