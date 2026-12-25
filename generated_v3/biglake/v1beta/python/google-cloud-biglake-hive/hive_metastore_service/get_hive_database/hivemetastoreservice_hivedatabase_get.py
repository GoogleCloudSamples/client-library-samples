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

# [START biglake_v1beta_hivemetastoreservice_hivedatabase_get]
import sys

import google.api_core.exceptions
from google.cloud import biglake_hive_v1beta

client = biglake_hive_v1beta.HiveMetastoreServiceClient()


def get_hive_database(catalog_id: str, database_id: str, project_id: str) -> None:
    """Retrieves metadata for a specific Hive database.

    Args:
        catalog_id: The ID of the Hive catalog.
        database_id: The ID of the Hive database.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/catalogs/{catalog_id}/databases/{database_id}"

    request = biglake_hive_v1beta.GetHiveDatabaseRequest(name=name)

    try:
        response = client.get_hive_database(request=request)
        print(f"Resource ID: {response.name}")
        if response.create_time:
            print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Location URI: {response.location_uri}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to retrieve Hive database {database_id} in catalog {catalog_id} for project {project_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END biglake_v1beta_hivemetastoreservice_hivedatabase_get]