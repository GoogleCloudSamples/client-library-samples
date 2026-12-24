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

# [START alloydb_v1alpha_alloydbadmin_restore_cluster]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def restore_cluster(
    cluster_id: str,
    project_id: str,
    location_id: str,
    backup_id: str,
    network_id: str,
) -> None:
    """Restores an AlloyDB cluster from an existing backup.

    Args:
        cluster_id: The caller-chosen ID of the new cluster to restore (for
          example, 'example-restored-cluster'). Must contain only lowercase
          letters, numbers, and hyphens.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the cluster and backup reside
          (for example, 'us-central1').
        backup_id: The ID of the source AlloyDB backup to restore from (for
          example, 'example-backup').
        network_id: The ID of the VPC network to which the restored cluster
          connects (for example, 'default').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    cluster = alloydb_v1alpha.Cluster(
        network_config=alloydb_v1alpha.Cluster.NetworkConfig(
            network=f"projects/{project_id}/global/networks/{network_id}"
        )
    )
    backup_source = alloydb_v1alpha.BackupSource(
        backup_name=f"projects/{project_id}/locations/{location_id}/backups/{backup_id}"
    )

    request = alloydb_v1alpha.RestoreClusterRequest(
        parent=parent,
        cluster_id=cluster_id,
        cluster=cluster,
        backup_source=backup_source,
    )

    try:
        operation = client.restore_cluster(request=request)
        response = operation.result()
        print(f"Cluster restored: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: RestoreCluster failed for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}, "
            f"backup_id={backup_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_restore_cluster]