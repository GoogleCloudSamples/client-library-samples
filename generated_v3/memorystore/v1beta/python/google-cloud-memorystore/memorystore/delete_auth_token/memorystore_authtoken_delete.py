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

# [START memorystore_v1beta_memorystore_authtoken_delete]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1beta

client = memorystore_v1beta.MemorystoreClient()


def delete_auth_token(
    project_id: str,
    location_id: str,
    instance_id: str,
    token_auth_user_id: str,
    auth_token_id: str,
) -> None:
    """Deletes an auth token for a token auth user in a Memorystore instance.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        instance_id: ID of the Instance (for example, 'example-instance-id')
        token_auth_user_id: ID of the TokenAuthUser (for example, 'example-tokenauthuser-id')
        auth_token_id: The ID of the auth token to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/instances/{instance_id}"
        f"/tokenAuthUsers/{token_auth_user_id}/authTokens/{auth_token_id}"
    )

    request = memorystore_v1beta.DeleteAuthTokenRequest(name=name)

    try:
        operation = client.delete_auth_token(request=request)
        print("Waiting for operation to complete...")
        operation.result()
        print(f"Deleted auth token: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete auth token '{auth_token_id}' for user '{token_auth_user_id}' "
            f"in instance '{instance_id}' (project='{project_id}', location='{location_id}'): {e}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1beta_memorystore_authtoken_delete]