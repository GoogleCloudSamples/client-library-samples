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

# [START biglake_v1beta_hivemetastoreservice_hivetable_delete]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1beta

client = biglake_hive_v1beta.HiveMetastoreServiceClient()


def delete_hive_table(catalog_id: str, database_id: str, table_id: str, project_id: str) -> None:
    """Deletes a Hive table in BigLake Metastore.

    Args:
        catalog_id: The ID of the Hive catalog.
        database_id: The ID of the Hive database.
        table_id: The ID of the Hive table to delete.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/catalogs/{catalog_id}/databases/{database_id}/tables/{table_id}"

    try:
        client.delete_hive_table(name=name)
        print(f"Deleted Hive table: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete Hive table {table_id} in database {database_id}, catalog {catalog_id}, project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1beta_hivemetastoreservice_hivetable_delete]