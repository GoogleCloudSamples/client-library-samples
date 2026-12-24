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

# [START memorystore_v1beta_memorystore_add_auth_token]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1beta


def add_auth_token(
    project_id: str,
    location_id: str,
    instance_id: str,
    token_auth_user_id: str,
) -> None:
    """Adds an authentication token to a token auth user in a Memorystore instance.

    Args:
        project_id: Google Cloud project ID.
        location_id: Google Cloud region where the instance is hosted.
        instance_id: ID of the existing Memorystore instance.
        token_auth_user_id: Identifier of the TokenAuthUser on the instance.
    """
    client = memorystore_v1beta.MemorystoreClient()

    token_auth_user = (
        f"projects/{project_id}/locations/{location_id}/instances/{instance_id}/"
        f"tokenAuthUsers/{token_auth_user_id}"
    )
    auth_token = memorystore_v1beta.AuthToken()

    try:
        operation = client.add_auth_token(
            request=memorystore_v1beta.AddAuthTokenRequest(
                token_auth_user=token_auth_user,
                auth_token=auth_token,
            )
        )
        response = operation.result()
        print(f"Auth token added: {response}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to add auth token for project_id={project_id} "
            f"location_id={location_id} instance_id={instance_id} "
            f"token_auth_user_id={token_auth_user_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1beta_memorystore_add_auth_token]