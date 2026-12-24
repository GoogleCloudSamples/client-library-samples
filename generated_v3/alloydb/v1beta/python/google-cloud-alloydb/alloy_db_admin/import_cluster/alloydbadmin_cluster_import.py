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

# [START alloydb_v1beta_alloydbadmin_import_cluster]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta


def import_cluster(
    project_id: str, location_id: str, cluster_id: str, gcs_uri: str
) -> None:
    """Imports data from Cloud Storage into an AlloyDB cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster is located.
        cluster_id: The ID of the AlloyDB cluster to import data into.
        gcs_uri: The Cloud Storage URI of the file to import, in the format 'gs://bucketName/fileName'.
    """
    client = alloydb_v1beta.AlloyDBAdminClient()
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    request = alloydb_v1beta.ImportClusterRequest(
        name=name,
        gcs_uri=gcs_uri,
        database="postgres",
        user="postgres",
        sql_import_options=alloydb_v1beta.ImportClusterRequest.SqlImportOptions(),
    )

    try:
        # ImportCluster initiates a long-running operation
        operation = client.import_cluster(request=request)
        response = operation.result()
        print(f"Cluster ID: {cluster_id}")
        print(f"Bytes Downloaded: {response.bytes_downloaded}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to import cluster {cluster_id} in project {project_id} "
            f"location {location_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END alloydb_v1beta_alloydbadmin_import_cluster]