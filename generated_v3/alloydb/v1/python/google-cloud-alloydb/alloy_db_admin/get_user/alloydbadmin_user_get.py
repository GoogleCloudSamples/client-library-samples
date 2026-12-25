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

# [START alloydb_v1_alloydbadmin_user_get]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1

client = alloydb_v1.AlloyDBAdminClient()


def get_user(project_id: str, location_id: str, cluster_id: str, user_id: str) -> None:
    """Retrieves an AlloyDB user.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster is located.
        cluster_id: The ID of the AlloyDB cluster.
        user_id: The username or identifier of the database user to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/users/{user_id}"
    )

    request = alloydb_v1.GetUserRequest(name=name)

    try:
        response = client.get_user(request=request)
        print(f"User retrieved: {response.name}")
        print(f"User type: {response.user_type}")
        print(f"Database roles: {list(response.database_roles)}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: Failed to retrieve AlloyDB user '{user_id}' in cluster '{cluster_id}' "
            f"(project_id='{project_id}', location_id='{location_id}'): {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_user_get]