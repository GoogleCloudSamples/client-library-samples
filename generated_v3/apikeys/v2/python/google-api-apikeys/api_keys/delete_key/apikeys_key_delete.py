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

# [START apikeys_v2_apikeys_key_delete]
import sys

import google.api_core.exceptions
from google.cloud import api_keys_v2

client = api_keys_v2.ApiKeysClient()


def delete_key(project_id: str, location_id: str, key_id: str) -> None:
    """Use the delete_key method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the API key resource.
        key_id: The identifier of the API key to delete, which can be user-specified at creation or server-generated and retrievable via ListKeys.
    """
    name = f"projects/{project_id}/locations/{location_id}/keys/{key_id}"

    try:
        operation = client.delete_key(name=name)
        deleted_key = operation.result()
        print(f"Deleted API key: {deleted_key.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPIError as e:
        print(
            f"Error: DeleteKey request failed for key {key_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END apikeys_v2_apikeys_key_delete]