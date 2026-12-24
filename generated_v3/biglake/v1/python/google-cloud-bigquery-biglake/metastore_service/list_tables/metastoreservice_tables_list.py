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

# [START biglake_v1_metastoreservice_tables_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1

client = bigquery_biglake_v1.MetastoreServiceClient()


def list_tables(location_id: str, catalog_id: str, database_id: str, project_id: str) -> None:
    """Use the list_tables method

    Args:
        location_id: The Google Cloud region where the BigLake metastore database is located (for example, 'us-central1').
        catalog_id: The identifier of the BigLake catalog. This is a caller-chosen identifier created with the catalog.
        database_id: The identifier of the BigLake database. This is a caller-chosen identifier created with the database.
        project_id: The Google Cloud project ID.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/databases/{database_id}"
    )

    request = bigquery_biglake_v1.ListTablesRequest(parent=parent)

    try:
        tables = client.list_tables(request=request)
        for table in tables:
            print(f"Table: {table.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListTables request failed for database {database_id} in catalog {catalog_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END biglake_v1_metastoreservice_tables_list]