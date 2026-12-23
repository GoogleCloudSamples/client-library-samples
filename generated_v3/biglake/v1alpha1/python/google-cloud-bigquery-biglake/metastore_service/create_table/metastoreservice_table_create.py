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

# [START biglake_v1alpha1_metastoreservice_table_create]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1alpha1


def create_table(
    location_id: str,
    project_id: str,
    catalog_id: str,
    database_id: str,
    table_id: str,
) -> None:
    """Creates a new BigLake table in a database.

    Args:
        location_id: The Google Cloud region where the BigLake metastore
          resources are located (for example, 'us-central1').
        project_id: The Google Cloud project ID.
        catalog_id: The ID of the parent Catalog.
        database_id: The ID of the parent Database.
        table_id: The ID to use for the table, which becomes the final
          component of the table resource name.
    """
    client = bigquery_biglake_v1alpha1.MetastoreServiceClient()

    parent = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/{catalog_id}/databases/{database_id}"
    )

    table = bigquery_biglake_v1alpha1.Table(
        type_=bigquery_biglake_v1alpha1.Table.Type.HIVE,
        hive_options=bigquery_biglake_v1alpha1.HiveTableOptions(
            table_type="EXTERNAL_TABLE",
            storage_descriptor=bigquery_biglake_v1alpha1.HiveTableOptions.StorageDescriptor(
                location_uri="gs://example-bucket/example-table",
            ),
        ),
    )

    try:
        response = client.create_table(
            parent=parent,
            table=table,
            table_id=table_id,
        )
        print(f"Created table: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Table type: {response.type_.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create table '{table_id}' in project '{project_id}', "
            f"location '{location_id}', catalog '{catalog_id}', database '{database_id}': {exc}",
            file=sys.stderr,
        )
        raise


# [END biglake_v1alpha1_metastoreservice_table_create]