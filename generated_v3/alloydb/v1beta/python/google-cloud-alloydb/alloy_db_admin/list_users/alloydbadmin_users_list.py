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

# [START alloydb_v1beta_alloydbadmin_users_list]
import sys

import google.api_core.exceptions
from google.cloud import alloydb_v1beta

client = alloydb_v1beta.AlloyDBAdminClient()


def list_users(project_id: str, location_id: str, cluster_id: str) -> None:
    """Lists AlloyDB users in a cluster.

    Args:
        project_id: The Google Cloud project ID hosting the AlloyDB cluster.
        location_id: The Google Cloud region where the AlloyDB cluster is located (for example, "us-central1").
        cluster_id: The ID of the existing AlloyDB cluster whose users to list.
    """
    parent = f"projects/{project_id}/locations/{location_id}/clusters/{cluster_id}"

    try:
        response = client.list_users(parent=parent)
        for user in response:
            print(f"User Name: {user.name}")
            print(f"User Type: {user.user_type}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: list_users failed for project_id={project_id}, location_id={location_id}, cluster_id={cluster_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END alloydb_v1beta_alloydbadmin_users_list]