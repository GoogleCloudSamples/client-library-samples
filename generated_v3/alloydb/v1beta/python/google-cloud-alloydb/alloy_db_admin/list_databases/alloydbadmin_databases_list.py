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

# [START alloydb_v1beta_alloydbadmin_databases_list]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def list_databases(project_id: str, location_id: str, cluster_id: str) -> None:
    """List databases in an AlloyDB cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the AlloyDB cluster.
        cluster_id: The ID of the AlloyDB cluster.
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    request = alloydb_v1beta.ListDatabasesRequest(
        parent=parent,
    )

    try:
        page_result = client.list_databases(request=request)
        for database in page_result:
            print(f"Database name: {database.name}")
    except google.api_core.exceptions.GoogleAPIError as error:
        print(
            f"error: failed to list databases for project={project_id} "
            f"location={location_id} cluster={cluster_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_databases_list]