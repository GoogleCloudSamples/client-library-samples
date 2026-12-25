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

# [START alloydb_v1_alloydbadmin_export_cluster]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def export_cluster(project_id: str, location_id: str, cluster_id: str) -> None:
    """Export an AlloyDB cluster database to Google Cloud Storage.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster is located.
        cluster_id: The ID of the existing AlloyDB cluster to export.
    """
    gcs_destination = alloydb_v1.GcsDestination(
        uri=f"gs://{project_id}-{cluster_id}/export.sql"
    )
    database = "postgres"
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    sql_export_options = alloydb_v1.ExportClusterRequest.SqlExportOptions()

    request = alloydb_v1.ExportClusterRequest(
        name=name,
        database=database,
        gcs_destination=gcs_destination,
        sql_export_options=sql_export_options,
    )

    try:
        operation = client.export_cluster(request=request)
        response = operation.result()
        print(f"Export completed successfully for cluster: {name}")
        print(f"Destination URI: {response.gcs_destination.uri}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to export cluster project_id={project_id} "
            f"location_id={location_id} cluster_id={cluster_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_export_cluster]