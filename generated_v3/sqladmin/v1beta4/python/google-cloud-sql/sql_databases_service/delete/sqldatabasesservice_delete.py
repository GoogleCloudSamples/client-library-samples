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

# [START sql_databases_service_delete]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def delete(project: str, instance_id: str, database_id: str) -> None:
    """Deletes a database from a Cloud SQL instance."""
    client = sqladmin_v1beta4.SqlDatabasesServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlDatabasesDeleteRequest(
        project=project,
        instance=instance_id,
        database=database_id,
    )

    try:
        operation = client.delete(request=request)
        print(f"Database deletion initiated for: {database_id}")
        print(f"Operation name: {operation.name}")
        print(f"Operation status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete database {database_id} on instance {instance_id} in {project}: {error}",
            file=sys.stderr,
        )
        raise


# [END sql_databases_service_delete]