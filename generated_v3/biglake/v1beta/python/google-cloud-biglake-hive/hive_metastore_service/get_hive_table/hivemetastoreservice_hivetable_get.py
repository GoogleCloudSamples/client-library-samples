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

# [START biglake_v1beta_hivemetastoreservice_hivetable_get]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1beta

client = biglake_hive_v1beta.HiveMetastoreServiceClient()


def get_hive_table(
    catalog_id: str, database_id: str, table_id: str, project_id: str
) -> None:
    """Retrieves metadata for a specific Hive table.

    Args:
        catalog_id: The ID of the Hive catalog.
        database_id: The ID of the Hive database.
        table_id: The ID of the Hive table to retrieve.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/catalogs/{catalog_id}/databases/{database_id}/tables/{table_id}"

    request = biglake_hive_v1beta.GetHiveTableRequest(name=name)

    try:
        response = client.get_hive_table(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Table Type: {response.table_type}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"error: Hive table not found (project_id={project_id}, catalog_id={catalog_id}, database_id={database_id}, table_id={table_id}): {e}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: Failed to retrieve Hive table (project_id={project_id}, catalog_id={catalog_id}, database_id={database_id}, table_id={table_id}): {e}",
            file=sys.stderr,
        )
        raise


# [END biglake_v1beta_hivemetastoreservice_hivetable_get]