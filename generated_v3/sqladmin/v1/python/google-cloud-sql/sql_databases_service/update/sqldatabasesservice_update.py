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

# [START sqladmin_v1_sqldatabasesservice_update]
import sys

from googleapiclient import discovery
from googleapiclient.errors import HttpError


def update(project_id: str, instance_id: str, database_id: str) -> None:
    """Updates a database in a Cloud SQL instance.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The Cloud SQL instance identifier.
        database_id: The name of the database to update.
    """
    service = discovery.build("sqladmin", "v1")

    try:
        # Retrieve the existing database to preserve immutable metadata and identifiers.
        database = (
            service.databases()
            .get(
                **{
                    "project": project_id,
                    "instance": instance_id,
                    "database": database_id,
                }
            )
            .execute()
        )

        # Update mutable database properties.
        database["collation"] = "utf8mb4_general_ci"

        operation = (
            service.databases()
            .update(
                **{
                    "project": project_id,
                    "instance": instance_id,
                    "database": database_id,
                    "body": database,
                }
            )
            .execute()
        )

        print(f"Database update operation name: {operation.get('name')}")
        print(f"Operation status: {operation.get('status')}")
    except HttpError as e:
        print(
            f"error: failed to update database {database_id} in instance {instance_id} (project {project_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1_sqldatabasesservice_update]