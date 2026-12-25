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

# [START memorystore_v1beta_memorystore_tokenauthusers_list]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1beta

client = memorystore_v1beta.MemorystoreClient()


def list_token_auth_users(
    project_id: str, location_id: str, instance_id: str
) -> None:
    """Lists token authentication users for a Memorystore instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Memorystore instance is
          located.
        instance_id: The ID of the Memorystore instance to list token auth users
          for.
    """
    parent = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"

    request = memorystore_v1beta.ListTokenAuthUsersRequest(
        parent=parent,
    )

    try:
        response = client.list_token_auth_users(request=request)
        for user in response:
            print(f"Token auth user: {user.name}, State: {user.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list token auth users for project={project_id} "
            f"location={location_id} instance={instance_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1beta_memorystore_tokenauthusers_list]