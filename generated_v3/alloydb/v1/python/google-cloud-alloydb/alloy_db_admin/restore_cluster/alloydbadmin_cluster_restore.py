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

# [START alloydb_v1_alloydbadmin_restore_cluster]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def restore_cluster(
    cluster_id: str,
    project_id: str,
    location_id: str,
    backup_id: str,
    network_id: str,
) -> None:
    """Restore an AlloyDB cluster from an existing backup.

    Args:
        cluster_id: The caller-specified ID of the new cluster.
        project_id: The Google Cloud project ID where the cluster is restored.
        location_id: The Google Cloud region where the cluster is restored (for example, 'us-central1').
        backup_id: The ID of the existing AlloyDB backup to restore from.
        network_id: The VPC network ID to which the restored cluster connects (for example, 'default').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    cluster = alloydb_v1.Cluster(
        network_config=alloydb_v1.Cluster.NetworkConfig(
            network=f"projects/{project_id}/global/networks/{network_id}"
        )
    )
    backup_source = alloydb_v1.BackupSource(
        backup_name=f"projects/{project_id}/locations/{location_id}/backups/{backup_id}"
    )

    request = alloydb_v1.RestoreClusterRequest(
        parent=parent,
        cluster_id=cluster_id,
        cluster=cluster,
        backup_source=backup_source,
    )

    try:
        operation = client.restore_cluster(request=request)
        response = operation.result()
        print(f"Cluster Name: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Database Version: {response.database_version.name}")
        print(f"Display Name: {response.display_name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to restore cluster {cluster_id!r} from backup {backup_id!r} "
            f"in project {project_id!r} location {location_id!r}: {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_restore_cluster]