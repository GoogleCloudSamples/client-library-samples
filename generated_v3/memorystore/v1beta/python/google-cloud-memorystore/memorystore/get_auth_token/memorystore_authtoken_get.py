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

# [START memorystore_v1beta_memorystore_authtoken_get]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1beta

client = memorystore_v1beta.MemorystoreClient()


def get_auth_token(
    project_id: str,
    location_id: str,
    instance_id: str,
    token_auth_user_id: str,
    auth_token_id: str,
) -> None:
    """Retrieves an existing authentication token for a Memorystore instance.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the Memorystore instance (for example, 'us-central1').
        instance_id: The ID of the Memorystore instance (for example, 'example-instance').
        token_auth_user_id: The ID of the token auth user (for example, 'example-user').
        auth_token_id: The ID of the auth token to retrieve (for example, 'example-token-1').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/instances/"
        f"{instance_id}/tokenAuthUsers/{token_auth_user_id}/authTokens/{auth_token_id}"
    )

    request = memorystore_v1beta.GetAuthTokenRequest(
        name=name,
    )

    try:
        response = client.get_auth_token(request=request)
        print(f"Auth Token Name: {response.name}")
        if response.create_time:
            print(f"Creation Date: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get auth token for project_id={project_id} "
            f"location={location_id} instance_id={instance_id} "
            f"token_auth_user_id={token_auth_user_id} auth_token_id={auth_token_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1beta_memorystore_authtoken_get]