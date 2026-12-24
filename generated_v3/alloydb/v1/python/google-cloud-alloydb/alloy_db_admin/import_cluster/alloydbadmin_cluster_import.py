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

# [START alloydb_v1_alloydbadmin_import_cluster]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1


def import_cluster(
    project_id: str, location_id: str, cluster_id: str, gcs_uri: str
) -> None:
    """Imports data into an AlloyDB cluster from Cloud Storage.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster is located.
        cluster_id: The ID of the target AlloyDB cluster.
        gcs_uri: The Cloud Storage URI of the source file to import.
    """
    client = alloydb_v1.AlloyDBAdminClient()
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    request = alloydb_v1.ImportClusterRequest(
        name=name,
        gcs_uri=gcs_uri,
        database="postgres",
        sql_import_options=alloydb_v1.ImportClusterRequest.SqlImportOptions(),
    )

    try:
        operation = client.import_cluster(request=request)
        response = operation.result()
        print(f"Cluster ID: {cluster_id}")
        print(f"Bytes Downloaded: {response.bytes_downloaded}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to import cluster project_id={project_id} "
            f"location_id={location_id} cluster_id={cluster_id} "
            f"gcs_uri={gcs_uri}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_import_cluster]