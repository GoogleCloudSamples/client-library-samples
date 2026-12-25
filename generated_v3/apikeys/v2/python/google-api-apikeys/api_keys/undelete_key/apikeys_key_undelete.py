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

# [START apikeys_v2_apikeys_undelete_key]
import sys

import google.api_core.exceptions
from google.cloud import api_keys_v2

client = api_keys_v2.ApiKeysClient()


def undelete_key(project_id: str, location_id: str, key_id: str) -> None:
    """Use the undelete_key method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location for the API key resource, which must be 'global'.
        key_id: The identifier of the deleted API key to undelete.
    """
    name = f"projects/{project_id}/locations/{location_id}/keys/{key_id}"

    request = api_keys_v2.UndeleteKeyRequest(name=name)

    try:
        # UndeleteKey returns a long-running operation
        operation = client.undelete_key(request=request)
        response = operation.result()
        print(f"Undeleted API key: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            "Error: Check that the API key exists in a soft-deleted state within the last 30 days and the ID is correct: "
            f"{e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UndeleteKey request failed for key {key_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END apikeys_v2_apikeys_undelete_key]