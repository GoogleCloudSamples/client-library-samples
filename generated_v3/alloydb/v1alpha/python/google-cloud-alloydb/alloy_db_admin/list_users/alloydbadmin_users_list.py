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

# [START alloydb_v1alpha_alloydbadmin_users_list]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1alpha

client = alloydb_v1alpha.AlloyDBAdminClient()


def list_users(project_id: str, location_id: str, cluster_id: str) -> None:
    """Lists users in an AlloyDB cluster.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the AlloyDB cluster is located (for example, 'us-central1').
        cluster_id: The caller-specified identifier of the AlloyDB cluster whose users are being listed.
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    request = alloydb_v1alpha.ListUsersRequest(
        parent=parent,
    )

    try:
        page_result = client.list_users(request=request)
        for user in page_result:
            print(f"User name: {user.name}")
            print(f"User type: {user.user_type}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: list_users failed for project_id={project_id} "
            f"location_id={location_id} cluster_id={cluster_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1alpha_alloydbadmin_users_list]