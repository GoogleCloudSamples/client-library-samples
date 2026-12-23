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

# [START alloydb_v1beta_alloydbcsqladmin_restore_from_cloud_sql]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta


def restore_from_cloud_sql(
    cluster_id: str,
    project_id: str,
    location_id: str,
    network_id: str,
    cloudsql_instance_id: str,
    backup_run_id: int,
) -> None:
    """Restores an AlloyDB cluster from a Cloud SQL backup.

    Args:
        cluster_id: The ID of the new AlloyDB cluster to create (for example,
            'example-restored-cluster').
        project_id: The Google Cloud project ID (for example,
            'example-project-id').
        location_id: The Google Cloud region (for example, 'us-central1').
        network_id: The VPC network ID (for example, 'example-network-id').
        cloudsql_instance_id: The source Cloud SQL instance ID (for example,
            'example-cloudsql-instance').
        backup_run_id: The numeric Cloud SQL backup run ID.
    """
    client = alloydb_v1beta.AlloyDBCSQLAdminClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    cluster = alloydb_v1beta.Cluster(
        database_version=alloydb_v1beta.DatabaseVersion.POSTGRES_15,
        network_config=alloydb_v1beta.Cluster.NetworkConfig(
            network=f"projects/{project_id}/global/networks/{network_id}"
        ),
    )

    cloudsql_backup_run_source = alloydb_v1beta.CloudSQLBackupRunSource(
        instance_id=cloudsql_instance_id,
        backup_run_id=backup_run_id,
    )

    request = alloydb_v1beta.RestoreFromCloudSQLRequest(
        parent=parent,
        cluster_id=cluster_id,
        cluster=cluster,
        cloudsql_backup_run_source=cloudsql_backup_run_source,
    )

    try:
        operation = client.restore_from_cloud_sql(request=request)
        response = operation.result()
        print(f"Cluster restored: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: restore_from_cloud_sql failed for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbcsqladmin_restore_from_cloud_sql]