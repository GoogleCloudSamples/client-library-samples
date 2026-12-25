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

# [START alloydb_v1alpha_alloydbadmin_user_create]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def create_user(
    user_id: str, project_id: str, location_id: str, cluster_id: str
) -> None:
    """Create a database user in an AlloyDB cluster.

    Args:
        user_id: The database username / ID of the user to create.
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster resides.
        cluster_id: The ID of the parent AlloyDB cluster.
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"
    user = alloydb_v1alpha.User(
        user_type=alloydb_v1alpha.User.UserType.ALLOYDB_BUILT_IN,
        password="example-secure-password",
    )

    try:
        response = client.create_user(
            parent=parent,
            user_id=user_id,
            user=user,
        )
        print(f"Created user: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: create_user failed for project={project_id}, "
            f"location={location_id}, cluster={cluster_id}, user={user_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END alloydb_v1alpha_alloydbadmin_user_create]