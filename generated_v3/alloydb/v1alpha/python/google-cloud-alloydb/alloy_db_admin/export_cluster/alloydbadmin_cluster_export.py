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

# [START alloydb_v1alpha_alloydbadmin_export_cluster]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha


def export_cluster(
    project_id: str,
    location_id: str,
    cluster_id: str,
    bucket_name: str,
) -> None:
    """Exports data from an AlloyDB cluster to Cloud Storage."""
    client = alloydb_v1alpha.AlloyDBAdminClient()
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    database = "postgres"
    gcs_destination = alloydb_v1alpha.GcsDestination(
        uri=f"gs://{bucket_name}/export.sql"
    )
    sql_export_options = alloydb_v1alpha.ExportClusterRequest.SqlExportOptions()

    request = alloydb_v1alpha.ExportClusterRequest(
        name=name,
        database=database,
        gcs_destination=gcs_destination,
        sql_export_options=sql_export_options,
    )

    try:
        operation = client.export_cluster(request=request)
        response = operation.result()
        print(f"Exported cluster {cluster_id} to {response.gcs_destination.uri}.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to export cluster {cluster_id} in {project_id}/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_export_cluster]