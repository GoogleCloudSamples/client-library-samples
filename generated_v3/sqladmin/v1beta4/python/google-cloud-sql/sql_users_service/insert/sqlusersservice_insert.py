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

# [START sqladmin_v1beta4_sqlusersservice_insert]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def insert(project_id: str, instance_id: str) -> None:
    """Inserts a new database user into a Cloud SQL instance.

    Args:
        project_id: The Google Cloud project ID.
        instance_id: The Cloud SQL instance ID.
    """
    client = sqladmin_v1beta4.SqlUsersServiceClient(transport="rest")
    project_value = project_id

    user = sqladmin_v1beta4.User(
        project=project_value,
        instance=instance_id,
        name="example_user",
        password="SecretPassword123!",
        host="%",
    )

    request = sqladmin_v1beta4.SqlUsersInsertRequest(
        project=project_value,
        instance=instance_id,
        body=user,
    )

    try:
        operation = client.insert(request=request)
        print(f"Operation name: {operation.name}")
        print(f"Operation status: {operation.status.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to insert user into Cloud SQL instance {instance_id} in project {project_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END sqladmin_v1beta4_sqlusersservice_insert]