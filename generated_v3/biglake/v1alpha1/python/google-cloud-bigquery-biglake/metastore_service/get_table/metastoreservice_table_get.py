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

# [START biglake_v1alpha1_metastoreservice_table_get]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1alpha1

client = bigquery_biglake_v1alpha1.MetastoreServiceClient()


def get_table(
    location_id: str,
    catalog_id: str,
    database_id: str,
    table_id: str,
    project_id: str,
) -> None:
    """Retrieves a BigLake table.

    Args:
        location_id: The Google Cloud region where the BigLake catalog is
          located (for example, 'us-central1').
        catalog_id: The ID of the BigLake catalog.
        database_id: The ID of the BigLake database.
        table_id: The ID of the BigLake table to retrieve.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/catalogs/"
        f"{catalog_id}/databases/{database_id}/tables/{table_id}"
    )

    request = bigquery_biglake_v1alpha1.GetTableRequest(
        name=name,
    )

    try:
        response = client.get_table(request=request)
        print(f"Retrieved table: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetTable request failed for table {table_id} in project "
            f"{project_id} (location: {location_id}): {e}",
            file=sys.stderr,
        )
# [END biglake_v1alpha1_metastoreservice_table_get]