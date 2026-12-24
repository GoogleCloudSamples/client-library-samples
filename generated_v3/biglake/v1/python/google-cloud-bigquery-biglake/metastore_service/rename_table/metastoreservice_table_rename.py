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

# [START biglake_v1_metastoreservice_rename_table]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1


def rename_table(
    location_id: str,
    catalog_id: str,
    database_id: str,
    table_id: str,
    new_table_id: str,
    project_id: str,
) -> None:
    """Renames an existing BigLake table within a database.

    Args:
        location_id: The Google Cloud region where the BigLake metastore is
          located (for example, 'us-central1').
        catalog_id: The ID of the BigLake catalog (for example,
          'example-catalog').
        database_id: The ID of the BigLake database (for example,
          'example-database').
        table_id: The ID of the existing BigLake table to rename (for example,
          'example-table').
        new_table_id: The new ID to assign to the table (for example,
          'example-new-table').
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
    """
    client = bigquery_biglake_v1.MetastoreServiceClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/"
        f"databases/{database_id}/tables/{table_id}"
    )
    new_name = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/"
        f"databases/{database_id}/tables/{new_table_id}"
    )

    request = bigquery_biglake_v1.RenameTableRequest(
        name=name,
        new_name=new_name,
    )

    try:
        response = client.rename_table(request=request)
        print(f"Renamed table: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to rename table {table_id} to {new_table_id} "
            f"(project={project_id}, location={location_id}, "
            f"catalog={catalog_id}, database={database_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1_metastoreservice_rename_table]