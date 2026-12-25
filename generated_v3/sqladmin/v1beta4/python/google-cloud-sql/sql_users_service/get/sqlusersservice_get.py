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

# [START sql_users_get]
import sys

import google.api_core.exceptions
from google.cloud import sqladmin_v1beta4


def get(project: str, instance_id: str, user_id: str) -> None:
    """Retrieves a database user from a Cloud SQL instance.

    Args:
        project: Google Cloud project ID.
        instance_id: Cloud SQL database instance ID.
        user_id: Database user name.
    """
    client = sqladmin_v1beta4.SqlUsersServiceClient(transport="rest")

    request = sqladmin_v1beta4.SqlUsersGetRequest(
        project=project,
        instance=instance_id,
        name=user_id,
    )

    try:
        response = client.get(request=request)
        print(f"User Name: {response.name}")
        print(f"Host: {response.host}")
        print(f"Instance: {response.instance}")
        print(f"Kind: {response.kind}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get Cloud SQL user {user_id!r} on instance {instance_id!r} in project {project!r}: {e}",
            file=sys.stderr,
        )
        raise
# [END sql_users_get]