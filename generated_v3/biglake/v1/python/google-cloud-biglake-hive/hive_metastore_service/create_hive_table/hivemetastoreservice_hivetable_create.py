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

# [START biglake_v1_hivemetastoreservice_hivetable_create]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1

client = biglake_hive_v1.HiveMetastoreServiceClient()


def create_hive_table(
    catalog_id: str, database_id: str, hive_table_id: str, project_id: str
) -> None:
    """Creates a Hive table in a specified catalog and database.

    Args:
        catalog_id: The ID of the Hive catalog.
        database_id: The ID of the Hive database (namespace).
        hive_table_id: The caller-chosen ID to assign to the new Hive table.
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/catalogs/{catalog_id}/databases/{database_id}"

    hive_table = biglake_hive_v1.HiveTable(
        storage_descriptor=biglake_hive_v1.StorageDescriptor(
            columns=[
                biglake_hive_v1.FieldSchema(name="id", type="string"),
            ]
        )
    )

    try:
        response = client.create_hive_table(
            parent=parent,
            hive_table=hive_table,
            hive_table_id=hive_table_id,
        )
        print(f"Created Hive table: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Table type: {response.table_type}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create Hive table {hive_table_id} in "
            f"project={project_id}, catalog={catalog_id}, database={database_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1_hivemetastoreservice_hivetable_create]