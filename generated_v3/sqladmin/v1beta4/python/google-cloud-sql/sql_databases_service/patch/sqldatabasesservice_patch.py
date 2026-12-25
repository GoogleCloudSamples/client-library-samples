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

# [START sqladmin_v1beta4_sqldatabasesservice_patch]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def patch(project_id: str, instance_id: str, database_id: str) -> None:
    """Updates database configuration using patch semantics.

    Args:
        project_id: The Google Cloud project ID containing the Cloud SQL instance.
        instance_id: The Cloud SQL instance ID, excluding the project ID.
        database_id: The name of the database inside the Cloud SQL instance.
    """
    client = sqladmin_v1beta4.SqlDatabasesServiceClient(transport="rest")

    # Construct the database resource containing updated configuration fields
    database = sqladmin_v1beta4.Database(
        charset="utf8mb4",
        collation="utf8mb4_general_ci",
    )

    project_name = project_id
    request = sqladmin_v1beta4.SqlDatabasesUpdateRequest(
        project=project_name,
        instance=instance_id,
        database=database_id,
        body=database,
    )

    try:
        operation = client.patch(request=request)
        print(f"Operation name: {operation.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to patch database '{database_id}' in instance '{instance_id}' (project '{project_id}'): {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqldatabasesservice_patch]