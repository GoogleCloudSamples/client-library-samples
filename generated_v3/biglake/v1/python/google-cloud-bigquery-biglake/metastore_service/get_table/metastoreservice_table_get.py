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

# [START biglake_v1_metastoreservice_table_get]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1

client = bigquery_biglake_v1.MetastoreServiceClient()


def get_table(
    location_id: str,
    catalog_id: str,
    database_id: str,
    table_id: str,
    project_id: str,
) -> None:
    """Retrieves a BigLake table.

    Args:
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        catalog_id: The identifier of the catalog (for example,
          'example-catalog').
        database_id: The identifier of the database (for example,
          'example-database').
        table_id: The identifier of the table (for example, 'example-table').
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}"
        f"/databases/{database_id}/tables/{table_id}"
    )

    request = bigquery_biglake_v1.GetTableRequest(name=name)

    try:
        response = client.get_table(request=request)
        print(f"Retrieved table: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"ETag: {response.etag}")
        print(f"Type: {response.type_.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get table {table_id} in database {database_id}, "
            f"catalog {catalog_id}, location {location_id}, project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1_metastoreservice_table_get]