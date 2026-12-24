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

# [START memorystore_v1beta_memorystore_tokenauthuser_get]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1beta


def get_token_auth_user(
    project_id: str,
    location_id: str,
    instance_id: str,
    token_auth_user_id: str,
) -> None:
    """Retrieves a token authentication user from a Memorystore instance.

    Args:
        project_id: Google Cloud project ID (for example, 'example-project-id').
        location_id: Google Cloud region where the instance is located (for
          example, 'us-central1').
        instance_id: Identifier of the Memorystore instance (for example,
          'example-instance-id').
        token_auth_user_id: Identifier of the token authentication user (for
          example, 'example-tokenauthuser-id').
    """
    client = memorystore_v1beta.MemorystoreClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"instances/{instance_id}/tokenAuthUsers/{token_auth_user_id}"
    )

    request = memorystore_v1beta.GetTokenAuthUserRequest(
        name=name,
    )

    try:
        response = client.get_token_auth_user(request=request)
        print(f"Retrieved token authentication user: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get token auth user {token_auth_user_id} in "
            f"project {project_id}, location {location_id}, instance {instance_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1beta_memorystore_tokenauthuser_get]