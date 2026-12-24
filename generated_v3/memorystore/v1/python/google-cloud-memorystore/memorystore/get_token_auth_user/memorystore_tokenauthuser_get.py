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

# [START memorystore_v1_memorystore_tokenauthuser_get]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1

client = memorystore_v1.MemorystoreClient()


def get_token_auth_user(
    project_id: str,
    location_id: str,
    instance_id: str,
    token_auth_user_id: str,
) -> None:
    """Retrieves a token auth user from a Memorystore instance.

    Args:
        project_id: Google Cloud project ID (for example, 'example-project-id').
        location_id: Google Cloud region of the instance (for example, 'us-central1').
        instance_id: ID of the Memorystore instance (for example, 'example-instance-id').
        token_auth_user_id: ID of the token auth user to retrieve (for example, 'example-user-id').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/instances/{instance_id}/tokenAuthUsers/{token_auth_user_id}"
    )

    request = memorystore_v1.GetTokenAuthUserRequest(
        name=name,
    )

    try:
        response = client.get_token_auth_user(request=request)
        print(f"Resource ID: {response.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get token auth user '{token_auth_user_id}' "
            f"for instance '{instance_id}' in project '{project_id}' "
            f"location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1_memorystore_tokenauthuser_get]