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

# [START memorystore_v1beta_memorystore_tokenauthuser_delete]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1beta


def delete_token_auth_user(
    project_id: str,
    location_id: str,
    instance_id: str,
    token_auth_user_id: str,
) -> None:
    """Deletes a token auth user in a Memorystore instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Memorystore instance is located (for example, 'us-central1').
        instance_id: The identifier of the Memorystore instance (for example, 'example-instance').
        token_auth_user_id: The identifier of the token auth user to delete (for example, 'example-user').
    """
    client = memorystore_v1beta.MemorystoreClient()

    name = f"projects/{project_id}/locations/{location_id}/instances/{instance_id}/tokenAuthUsers/{token_auth_user_id}"

    try:
        request = memorystore_v1beta.DeleteTokenAuthUserRequest(name=name)
        operation = client.delete_token_auth_user(request=request)
        operation.result()
        print(f"Deleted token auth user: {name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"error: token auth user not found (project_id={project_id}, location_id={location_id}, instance_id={instance_id}, token_auth_user_id={token_auth_user_id}): {exc}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete token auth user (project_id={project_id}, location_id={location_id}, instance_id={instance_id}, token_auth_user_id={token_auth_user_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1beta_memorystore_tokenauthuser_delete]