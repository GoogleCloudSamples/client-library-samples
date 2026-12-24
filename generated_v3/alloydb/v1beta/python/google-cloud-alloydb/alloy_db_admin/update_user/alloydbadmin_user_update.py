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

# [START alloydb_v1beta_alloydbadmin_user_update]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta
from google.protobuf import field_mask_pb2

client = alloydb_v1beta.AlloyDBAdminClient()


def update_user(
    project_id: str, location_id: str, cluster_id: str, user_id: str
) -> None:
    """Updates a database user in an AlloyDB cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The AlloyDB location ID (for example, 'us-central1').
        cluster_id: The ID of the parent AlloyDB cluster.
        user_id: The username of the database user to update.
    """
    user_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"clusters/{cluster_id}/users/{user_id}"
    )

    user = alloydb_v1beta.User(
        name=user_name,
        database_roles=["alloydbsuperuser"],
    )
    update_mask = field_mask_pb2.FieldMask(paths=["database_roles"])

    try:
        response = client.update_user(user=user, update_mask=update_mask)
        print(f"Updated user: {response.name}")
        print(f"Roles: {response.database_roles}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update user {user_id} in cluster {cluster_id} "
            f"(project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_user_update]