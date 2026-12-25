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

# [START biglake_v1beta_hivemetastoreservice_hivedatabase_delete]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1beta

client = biglake_hive_v1beta.HiveMetastoreServiceClient()


def delete_hive_database(catalog_id: str, project_id: str, database_id: str) -> None:
    """Deletes a Hive database from a catalog.

    Args:
        catalog_id: The ID of the Hive catalog containing the database to delete.
        project_id: The Google Cloud project ID.
        database_id: The ID of the Hive database to delete.
    """
    name = f"projects/{project_id}/catalogs/{catalog_id}/databases/{database_id}"

    request = biglake_hive_v1beta.DeleteHiveDatabaseRequest(
        name=name,
    )

    try:
        client.delete_hive_database(request=request)
        print(f"Deleted Hive database: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete Hive database (project_id={project_id}, catalog_id={catalog_id}, database_id={database_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1beta_hivemetastoreservice_hivedatabase_delete]