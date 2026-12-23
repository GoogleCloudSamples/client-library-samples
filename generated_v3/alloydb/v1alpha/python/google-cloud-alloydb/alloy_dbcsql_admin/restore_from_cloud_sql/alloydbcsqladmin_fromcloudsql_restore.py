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

# [START alloydb_v1alpha_alloydbcsqladmin_restore_from_cloud_sql]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha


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
        cluster_id: The ID of the new AlloyDB cluster.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the new cluster.
        network_id: The VPC network ID.
        cloudsql_instance_id: The source Cloud SQL instance ID.
        backup_run_id: The source Cloud SQL backup run ID.
    """
    client = alloydb_v1alpha.AlloyDBCSQLAdminClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    cluster = alloydb_v1alpha.Cluster(
        network=f"projects/{project_id}/global/networks/{network_id}",
        database_version=alloydb_v1alpha.DatabaseVersion.POSTGRES_15,
    )
    cloudsql_backup_run_source = alloydb_v1alpha.CloudSQLBackupRunSource(
        project=str(project_id),
        instance_id=cloudsql_instance_id,
        backup_run_id=backup_run_id,
    )

    request = alloydb_v1alpha.RestoreFromCloudSQLRequest(
        parent=parent,
        cluster_id=cluster_id,
        cluster=cluster,
        cloudsql_backup_run_source=cloudsql_backup_run_source,
    )

    try:
        operation = client.restore_from_cloud_sql(request=request)
        response = operation.result()
        print(f"Cluster Name: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Database Version: {response.database_version.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: restore_from_cloud_sql failed for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}, "
            f"cloudsql_instance_id={cloudsql_instance_id}: {err}",
            file=sys.stderr,
        )
        raise


# [END alloydb_v1alpha_alloydbcsqladmin_restore_from_cloud_sql]