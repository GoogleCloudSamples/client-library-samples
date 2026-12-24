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

# [START biglake_v1alpha1_metastoreservice_database_delete]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1alpha1

client = bigquery_biglake_v1alpha1.MetastoreServiceClient()


def delete_database(location_id: str, catalog_id: str, database_id: str, project_id: str) -> None:
    """Delete a BigLake database.

    Args:
        location_id: The Google Cloud region where the BigLake service is located (for example, 'us-central1').
        catalog_id: The ID of the BigLake catalog containing the database.
        database_id: The ID of the BigLake database to delete.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/databases/{database_id}"

    try:
        response = client.delete_database(name=name)
        print(f"Deleted database: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete database {database_id} in catalog {catalog_id} "
            f"(project_id={project_id}, location_id={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1alpha1_metastoreservice_database_delete]