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

# [START alloydb_v1alpha_alloydbadmin_import_cluster]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def import_cluster(
    project_id: str, location_id: str, cluster_id: str, gcs_uri: str
) -> None:
    """Import a SQL file from Cloud Storage into an AlloyDB cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region hosting the AlloyDB cluster (for example, 'us-central1').
        cluster_id: The ID of the target AlloyDB cluster.
        gcs_uri: The Cloud Storage URI of the source file to import, formatted as 'gs://example-bucket/example-file'.
    """
    name = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    request = alloydb_v1alpha.ImportClusterRequest(
        name=name,
        gcs_uri=gcs_uri,
        database="postgres",
        sql_import_options=alloydb_v1alpha.ImportClusterRequest.SqlImportOptions(),
    )

    try:
        operation = client.import_cluster(request=request)
        # ImportCluster is a long-running operation; wait for it to complete.
        response = operation.result()
        print(f"Import completed successfully: {response}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to import cluster {cluster_id} in {project_id}/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_import_cluster]