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

# [START dataform_v1_dataform_fetch_git_ahead_behind]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1


def fetch_git_ahead_behind(
    project_id: str, location_id: str, repository_id: str, workspace_id: str
) -> None:
    """Fetches the number of commits ahead and behind for a Dataform workspace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dataform location name (for example, us-central1).
        repository_id: The Dataform repository ID.
        workspace_id: The Dataform workspace ID.
    """
    client = dataform_v1.DataformClient()

    name = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}/workspaces/{workspace_id}"

    request = dataform_v1.FetchGitAheadBehindRequest(name=name)

    try:
        response = client.fetch_git_ahead_behind(request=request)
        print(f"Commits ahead: {response.commits_ahead}")
        print(f"Commits behind: {response.commits_behind}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: FetchGitAheadBehind request failed for workspace {workspace_id} in repository {repository_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1_dataform_fetch_git_ahead_behind]