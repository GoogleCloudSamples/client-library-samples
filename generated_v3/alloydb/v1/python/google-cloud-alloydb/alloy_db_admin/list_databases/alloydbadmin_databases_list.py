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

# [START alloydb_v1_alloydbadmin_databases_list]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def list_databases(project_id: str, location_id: str, cluster_id: str) -> None:
    """Lists databases in a specified AlloyDB cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region containing the AlloyDB cluster (for example, 'us-central1').
        cluster_id: The ID of the AlloyDB cluster containing the databases to list.
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    request = alloydb_v1.ListDatabasesRequest(
        parent=parent,
    )

    try:
        page_result = client.list_databases(request=request)
        for database in page_result:
            print(f"Database: {database.name}")
            print(f"  Charset: {database.charset}")
            print(f"  Collation: {database.collation}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to list databases for project={project_id}, "
            f"location={location_id}, cluster={cluster_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_databases_list]