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

# [START biglake_v1_metastoreservice_table_update]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1
from google.protobuf import field_mask_pb2


def update_table(
    location_id: str,
    catalog_id: str,
    database_id: str,
    table_id: str,
    project_id: str,
) -> None:
    """Updates an existing BigLake table.

    Args:
        location_id: The Google Cloud region where the BigLake metastore is
          located (for example, 'us-central1').
        catalog_id: The identifier of the BigLake catalog.
        database_id: The identifier of the BigLake database.
        table_id: The identifier of the BigLake table to update.
        project_id: The Google Cloud project ID.
    """
    client = bigquery_biglake_v1.MetastoreServiceClient()

    table_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"catalogs/{catalog_id}/databases/{database_id}/tables/{table_id}"
    )
    table = bigquery_biglake_v1.Table(
        name=table_name,
        type_=bigquery_biglake_v1.Table.Type.HIVE,
    )
    update_mask = field_mask_pb2.FieldMask(paths=["type"])

    try:
        response = client.update_table(
            table=table,
            update_mask=update_mask,
        )
        print(f"Updated table: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: update_table failed for project={project_id} "
            f"location={location_id} catalog={catalog_id} "
            f"database={database_id} table={table_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END biglake_v1_metastoreservice_table_update]