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

# [START gkehub_v1_gkehub_scopes_list]
import sys

import google.api_core.exceptions
from google.cloud import gkehub_v1

client = gkehub_v1.GkeHubClient()


def list_scopes(project_id: str, location_id: str) -> None:
    """Lists GKE Hub scopes in a specified project and location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location for the scope parent (typically 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.list_scopes(parent=parent)
        for scope in response:
            print(f"Scope name: {scope.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list scopes (project_id={project_id}, location_id={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END gkehub_v1_gkehub_scopes_list]