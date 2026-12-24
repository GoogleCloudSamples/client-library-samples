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

# [START alloydb_v1alpha_alloydbadmin_database_create]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def create_database(
    database_id: str, project_id: str, location_id: str, cluster_id: str
) -> None:
    """Creates a database in an AlloyDB cluster.

    Args:
        database_id: The caller-chosen ID for the new database (for example, 'example_db').
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the AlloyDB cluster (for example, 'us-central1').
        cluster_id: The ID of the parent AlloyDB cluster.
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    database = alloydb_v1alpha.Database(
        charset="UTF8",
    )

    try:
        response = client.create_database(
            parent=parent,
            database_id=database_id,
            database=database,
        )
        print(f"Created database: {response.name}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: failed to create database {database_id!r} in cluster {cluster_id!r} "
            f"(project={project_id!r}, location={location_id!r}): {exc}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_database_create]