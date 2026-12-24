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

# [START alloydb_v1_alloydbadmin_user_create]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1


def create_user(user_id: str, project_id: str, location_id: str, cluster_id: str) -> None:
    """Creates a database user in an AlloyDB cluster.

    Args:
        user_id: Caller-chosen database username to create (for example, 'example_user').
        project_id: The Google Cloud project ID.
        location_id: The region of the AlloyDB cluster (for example, 'us-central1').
        cluster_id: The ID of the target AlloyDB cluster.
    """
    client = alloydb_v1.AlloyDBAdminClient()
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    user = alloydb_v1.User(
        user_type=alloydb_v1.User.UserType.ALLOYDB_BUILT_IN,
        password="AlloyDbPass123!",
        database_roles=["alloydbsuperuser"],
    )

    try:
        response = client.create_user(
            parent=parent,
            user_id=user_id,
            user=user,
        )
        print(f"Created user: {response.name}")
        print(f"Database roles: {list(response.database_roles)}")
        print(f"User type: {response.user_type.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create user {user_id!r} in cluster {cluster_id!r} "
            f"(project={project_id!r}, location={location_id!r}): {error}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1_alloydbadmin_user_create]