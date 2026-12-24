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

# [START biglake_delete_table]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1


def delete_table(
    location_id: str,
    catalog_id: str,
    database_id: str,
    table_id: str,
    project_id: str,
) -> None:
    """Deletes a BigLake table from the specified database and catalog.

    Args:
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        catalog_id: The caller-specified ID of the BigLake catalog.
        database_id: The caller-specified ID of the BigLake database.
        table_id: The caller-specified ID of the BigLake table to delete.
        project_id: The Google Cloud project ID.
    """
    client = bigquery_biglake_v1.MetastoreServiceClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/{catalog_id}/databases/{database_id}/tables/{table_id}"
    )

    try:
        response = client.delete_table(name=name)
        print(f"Deleted table: {response.name}")
    except google.api_core.exceptions.NotFound as error:
        print(
            f"error: table not found (project_id={project_id}, "
            f"location_id={location_id}, catalog_id={catalog_id}, "
            f"database_id={database_id}, table_id={table_id}): {error}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete table (project_id={project_id}, "
            f"location_id={location_id}, catalog_id={catalog_id}, "
            f"database_id={database_id}, table_id={table_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END biglake_delete_table]