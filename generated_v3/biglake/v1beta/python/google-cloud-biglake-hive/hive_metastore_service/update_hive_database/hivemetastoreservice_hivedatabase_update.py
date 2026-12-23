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

# [START biglake_v1beta_hivemetastoreservice_hivedatabase_update]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1beta
from google.protobuf import field_mask_pb2

client = biglake_hive_v1beta.HiveMetastoreServiceClient()


def update_hive_database(catalog_id: str, database_id: str, project_id: str) -> None:
    """Update an existing Hive database description.

    Args:
        catalog_id: The ID of the Hive catalog containing the database.
        database_id: The ID of the Hive database to update.
        project_id: The Google Cloud project ID.
    """
    hive_database = biglake_hive_v1beta.HiveDatabase(
        name=f"projects/{project_id}/catalogs/{catalog_id}/databases/{database_id}",
        description="Updated database description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        response = client.update_hive_database(
            hive_database=hive_database,
            update_mask=update_mask,
        )
        print(f"Updated Hive database: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: failed to update Hive database {database_id} in catalog {catalog_id} for project {project_id}: {exc}",
            file=sys.stderr,
        )
        raise


# [END biglake_v1beta_hivemetastoreservice_hivedatabase_update]