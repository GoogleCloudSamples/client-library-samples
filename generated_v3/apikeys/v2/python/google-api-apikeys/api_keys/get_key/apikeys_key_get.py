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

# [START apikeys_v2_apikeys_key_get]
import sys

import google.api_core.exceptions
from google.cloud import api_keys_v2

client = api_keys_v2.ApiKeysClient()


def get_key(project_id: str, location_id: str, key_id: str) -> None:
    """Use the get_key method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location for the resource. Set to 'global' because API keys are global resources.
        key_id: The identifier of the API key, either server-generated (UUID) or caller-specified at key creation.
    """
    name = f"projects/{project_id}/locations/{location_id}/keys/{key_id}"

    try:
        request = api_keys_v2.GetKeyRequest(name=name)
        response = client.get_key(request=request)
        print(f"Retrieved API key: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the resource exists and the key ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetKey request failed for key {key_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END apikeys_v2_apikeys_key_get]