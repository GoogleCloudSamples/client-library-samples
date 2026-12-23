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

# [START memorystore_v1_memorystore_authtoken_get]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1

client = memorystore_v1.MemorystoreClient()


def get_auth_token(project_id: str, location_id: str, instance_id: str, token_auth_user_id: str, auth_token_id: str) -> None:
    """Use the get_auth_token method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the instance is located.
        instance_id: The ID of the Memorystore instance.
        token_auth_user_id: The ID of the token auth user.
        auth_token_id: The ID of the auth token.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/instances/{instance_id}/"
        f"tokenAuthUsers/{token_auth_user_id}/authTokens/{auth_token_id}"
    )

    request = memorystore_v1.GetAuthTokenRequest(name=name)

    try:
        response = client.get_auth_token(request=request)
        print(f"Retrieved auth token: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetAuthToken request failed for auth token {auth_token_id} "
            f"under token auth user {token_auth_user_id} in instance {instance_id}, "
            f"location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END memorystore_v1_memorystore_authtoken_get]