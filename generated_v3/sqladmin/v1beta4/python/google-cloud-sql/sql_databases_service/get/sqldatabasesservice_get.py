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

# [START sqladmin_v1beta4_sqldatabasesservice_get]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def get(project_id: str, instance_id: str, database_id: str) -> None:
    """Retrieves information about a database in a Cloud SQL instance."""
    client = sqladmin_v1beta4.SqlDatabasesServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlDatabasesGetRequest(
        instance=instance_id,
        database=database_id,
        **{"project": project_id},
    )

    try:
        response = client.get(request=request)
        print(f"Name: {response.name}")
        print(f"Charset: {response.charset}")
        print(f"Collation: {response.collation}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get database {database_id} on instance {instance_id} in project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqldatabasesservice_get]