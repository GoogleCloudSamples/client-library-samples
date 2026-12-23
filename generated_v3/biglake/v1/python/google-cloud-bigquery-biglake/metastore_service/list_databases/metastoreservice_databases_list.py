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

# [START biglake_v1_metastoreservice_databases_list]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1

client = bigquery_biglake_v1.MetastoreServiceClient()


def list_databases(location_id: str, catalog_id: str, project_id: str) -> None:
    """Lists databases in a BigLake catalog.

    Args:
        location_id: The Google Cloud region where the BigLake catalog is located.
        catalog_id: The ID of the BigLake catalog to list databases from.
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"

    request = bigquery_biglake_v1.ListDatabasesRequest(
        parent=parent,
    )

    try:
        response = client.list_databases(request=request)
        for database in response:
            print(f"Database: {database.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListDatabases request failed for catalog {catalog_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END biglake_v1_metastoreservice_databases_list]