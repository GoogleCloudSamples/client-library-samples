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

# [START memorystore_v1_memorystore_authtokens_list]
import sys

import google.api_core.exceptions
from google.cloud import memorystore_v1

client = memorystore_v1.MemorystoreClient()


def list_auth_tokens(
    project_id: str, location_id: str, instance_id: str, token_auth_user_id: str
) -> None:
    """Lists auth tokens for a token auth user in a Memorystore instance.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the instance is located (for
          example, 'us-central1').
        instance_id: The caller-chosen ID of the Memorystore instance (for
          example, 'example-instance-id').
        token_auth_user_id: The caller-chosen ID of the token auth user (for
          example, 'example-tokenauthuser-id').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/instances/"
        f"{instance_id}/tokenAuthUsers/{token_auth_user_id}"
    )

    request = memorystore_v1.ListAuthTokensRequest(parent=parent)

    try:
        response = client.list_auth_tokens(request=request)
        for auth_token in response:
            print(f"Auth token: {auth_token.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list auth tokens for project_id={project_id}, "
            f"location_id={location_id}, instance_id={instance_id}, "
            f"token_auth_user_id={token_auth_user_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END memorystore_v1_memorystore_authtokens_list]