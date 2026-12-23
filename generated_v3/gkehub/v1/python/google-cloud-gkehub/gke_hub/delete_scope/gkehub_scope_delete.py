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

# [START gkehub_v1_gkehub_scope_delete]
import sys

import google.api_core.exceptions
from google.cloud import gkehub_v1

client = gkehub_v1.GkeHubClient()


def delete_scope(project_id: str, location_id: str, scope_id: str) -> None:
    """Deletes a Fleet scope.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or 'global' where the Scope is located.
        scope_id: The client-assigned ID of the Scope to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/scopes/{scope_id}"

    try:
        operation = client.delete_scope(name=name)
        operation.result()
        print(f"Deleted scope: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the scope exists and the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteScope request failed for scope {scope_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END gkehub_v1_gkehub_scope_delete]