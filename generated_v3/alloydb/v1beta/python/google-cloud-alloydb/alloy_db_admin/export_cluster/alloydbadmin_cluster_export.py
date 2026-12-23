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

# [START alloydb_v1beta_alloydbadmin_export_cluster]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def export_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Export an AlloyDB cluster to Cloud Storage.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID.
        cluster_id: The ID of the AlloyDB cluster to export.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    gcs_destination = alloydb_v1beta.GcsDestination(
        uri=f"gs://{project_id}-{cluster_id}/export.sql"
    )
    database = "postgres"
    sql_export_options = alloydb_v1beta.ExportClusterRequest.SqlExportOptions()

    request = alloydb_v1beta.ExportClusterRequest(
        name=name,
        gcs_destination=gcs_destination,
        database=database,
        sql_export_options=sql_export_options,
    )

    try:
        operation = client.export_cluster(request=request)
        # Wait for the export operation to complete.
        response = operation.result()
        print(f"Cluster ID: {cluster_id}")
        print(f"Destination URI: {response.gcs_destination.uri}")
        print(f"Operation Name: {operation.operation.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: export_cluster failed for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}: {e.message}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_export_cluster]