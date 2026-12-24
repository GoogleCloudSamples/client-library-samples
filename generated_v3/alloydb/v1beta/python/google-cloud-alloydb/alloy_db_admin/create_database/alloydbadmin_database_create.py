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

# [START alloydb_v1beta_alloydbadmin_database_create]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def create_database(
    database_id: str, project_id: str, location_id: str, cluster_id: str
) -> None:
    """Create a database in an AlloyDB cluster.

    Args:
        database_id: The ID of the database to create.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the AlloyDB cluster.
        cluster_id: The AlloyDB cluster ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    database = alloydb_v1beta.Database(charset="UTF8")

    try:
        response = client.create_database(
            parent=parent,
            database_id=database_id,
            database=database,
        )
        print(f"Created database: {response.name}")
        print(f"Charset: {response.charset}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: create_database failed for project_id={project_id}, "
            f"location_id={location_id}, cluster_id={cluster_id}, "
            f"database_id={database_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_database_create]