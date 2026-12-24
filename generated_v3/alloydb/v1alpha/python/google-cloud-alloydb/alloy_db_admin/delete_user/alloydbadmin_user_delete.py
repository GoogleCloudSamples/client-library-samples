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

# [START alloydb_v1alpha_alloydbadmin_user_delete]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def delete_user(
    project_id: str, location_id: str, cluster_id: str, user_id: str
) -> None:
    """Deletes an AlloyDB database user.

    Args:
        project_id: The Google Cloud project ID hosting the AlloyDB cluster.
        location_id: The Google Cloud region where the AlloyDB cluster resides
          (for example, 'us-central1').
        cluster_id: The ID of the AlloyDB cluster.
        user_id: The username of the database user to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}/users/{user_id}"
    )

    try:
        client.delete_user(name=name)
        print(f"Deleted user: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete user {user_id!r} in cluster {cluster_id!r}, "
            f"location {location_id!r}, project {project_id!r}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_user_delete]