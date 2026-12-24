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

# [START alloydb_v1_alloydbcsqladmin_restore_from_cloud_sql]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1


def restore_from_cloud_sql(
    cluster_id: str,
    project_id: str,
    location_id: str,
    network_id: str,
    cloudsql_instance_id: str,
    backup_run_id: int,
) -> None:
    """Restores an AlloyDB cluster from a Cloud SQL backup run.

    Args:
        cluster_id: Caller-chosen ID for the new AlloyDB cluster.
        project_id: Google Cloud project ID.
        location_id: Target region for the AlloyDB cluster.
        network_id: ID of an existing VPC network in the same project.
        cloudsql_instance_id: Source Cloud SQL instance ID.
        backup_run_id: Source Cloud SQL backup run ID.
    """
    client = alloydb_v1.AlloyDBCSQLAdminClient()

    cluster = alloydb_v1.Cluster(
        network=f"projects/{project_id}/global/networks/{network_id}",
        database_version=alloydb_v1.DatabaseVersion.POSTGRES_15,
    )
    parent = f"projects/{project_id}/locations/{location_id}"
    cloudsql_backup_run_source = alloydb_v1.CloudSQLBackupRunSource(
        project=str(project_id),
        instance_id=cloudsql_instance_id,
        backup_run_id=backup_run_id,
    )

    request = alloydb_v1.RestoreFromCloudSQLRequest(
        parent=parent,
        cluster_id=cluster_id,
        cluster=cluster,
        cloudsql_backup_run_source=cloudsql_backup_run_source,
    )

    try:
        operation = client.restore_from_cloud_sql(request=request)
        print(f"Waiting for operation {operation.operation.name} to complete...")
        response = operation.result()
        print(f"Resource ID: {response.name}")
        if response.display_name:
            print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"State: {response.state.name}")
        print(f"UID: {response.uid}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to restore cluster {cluster_id} in "
            f"projects/{project_id}/locations/{location_id} from Cloud SQL "
            f"instance {cloudsql_instance_id} backup {backup_run_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbcsqladmin_restore_from_cloud_sql]