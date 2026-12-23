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

# [START biglake_v1_hivemetastoreservice_hivedatabase_create]
import sys

from google.api_core import exceptions
from google.cloud import biglake_hive_v1


def create_hive_database(
    catalog_id: str, hive_database_id: str, project_id: str
) -> None:
    """Creates a Hive database under an existing catalog.

    Args:
        catalog_id: The ID of the Hive catalog (for example, 'example_catalog_id').
        hive_database_id: The ID to use for the Hive database (maximum length 128 characters).
        project_id: The Google Cloud project ID.
    """
    client = biglake_hive_v1.HiveMetastoreServiceClient()

    hive_database = biglake_hive_v1.HiveDatabase(description="Example Hive database")
    parent = f"projects/{project_id}/catalogs/{catalog_id}"

    try:
        response = client.create_hive_database(
            parent=parent,
            hive_database=hive_database,
            hive_database_id=hive_database_id,
        )
        print(f"Created Hive database: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create Hive database '{hive_database_id}' in catalog '{catalog_id}' (project '{project_id}'): {error}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1_hivemetastoreservice_hivedatabase_create]