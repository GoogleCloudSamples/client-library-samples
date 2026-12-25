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

# [START cloudshell_v1_cloudshellservice_add_public_key]
import sys

import google.api_core.exceptions
from google.cloud import shell_v1


def add_public_key(user_id: str, environment_id: str, key: str) -> None:
    """Adds a public SSH key to a Cloud Shell environment."""
    client = shell_v1.CloudShellServiceClient()

    environment = f"users/{user_id}/environments/{environment_id}"
    request = shell_v1.AddPublicKeyRequest(
        environment=environment,
        key=key,
    )

    try:
        operation = client.add_public_key(request=request)
        response = operation.result()
        print(f"Added public key: {response.key}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the environment exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: AddPublicKey request failed for environment {environment}: {e}",
            file=sys.stderr,
        )
# [END cloudshell_v1_cloudshellservice_add_public_key]