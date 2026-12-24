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

# [START biglake_v1_metastoreservice_database_update]
import sys

import google.api_core.exceptions
from google.cloud import bigquery_biglake_v1
from google.protobuf import field_mask_pb2

client = bigquery_biglake_v1.MetastoreServiceClient()


def update_database(location_id: str, catalog_id: str, database_id: str, project_id: str) -> None:
    """Use the update_database method

    Args:
        location_id: The Google Cloud region where the BigLake service and catalog are located (for example, 'us-central1').
        catalog_id: The identifier of the BigLake catalog containing the database.
        database_id: The identifier of the BigLake database to update.
        project_id: The Google Cloud project ID.
    """
    database_name = f"projects/{project_id}/locations/{location_id}/catalogs/{catalog_id}/databases/{database_id}"
    database = bigquery_biglake_v1.Database(
        name=database_name,
        hive_options=bigquery_biglake_v1.HiveDatabaseOptions(
            parameters={"updated": "true"}
        ),
    )
    update_mask = field_mask_pb2.FieldMask(paths=["hive_options.parameters"])

    try:
        response = client.update_database(database=database, update_mask=update_mask)
        print(f"Updated database: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the catalog and database exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateDatabase request failed for database {database_id} in catalog {catalog_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END biglake_v1_metastoreservice_database_update]