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

# [START dataform_v1_dataform_pull_git_commits]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1


def pull_git_commits(
    project_id: str, location_id: str, repository_id: str, workspace_id: str
) -> None:
    """Pulls Git commits from the remote repository into a Dataform workspace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dataform region or location.
        repository_id: The ID of the Dataform repository.
        workspace_id: The ID of the Dataform workspace.
    """
    client = dataform_v1.DataformClient()

    author = dataform_v1.CommitAuthor(
        name="Dataform User",
        email_address="noreply@example.com",
    )
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/repositories/{repository_id}/workspaces/{workspace_id}"
    )

    request = dataform_v1.PullGitCommitsRequest(
        name=name,
        author=author,
    )

    try:
        client.pull_git_commits(request=request)
        print(f"Successfully pulled Git commits into workspace: {workspace_id}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to pull Git commits for project_id={project_id}, "
            f"location_id={location_id}, repository_id={repository_id}, "
            f"workspace_id={workspace_id}: {exc}",
            file=sys.stderr,
        )
        raise


# [END dataform_v1_dataform_pull_git_commits]