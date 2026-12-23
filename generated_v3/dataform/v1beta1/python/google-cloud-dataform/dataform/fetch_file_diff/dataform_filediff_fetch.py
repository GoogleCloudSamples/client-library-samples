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

# [START dataform_fetch_file_diff]
import sys

from google.api_core import exceptions
from google.cloud import dataform_v1beta1


def fetch_file_diff(
    project_id: str,
    location_id: str,
    repository_id: str,
    workspace_id: str,
    path: str,
) -> None:
    """Fetches the uncommitted Git diff for a file in a Dataform workspace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dataform region or location (for example, us-central1).
        repository_id: The identifier of the Dataform repository.
        workspace_id: The identifier of the Dataform workspace.
        path: The file path relative to the workspace root.
    """
    client = dataform_v1beta1.DataformClient()

    workspace = client.workspace_path(
        project_id, location_id, repository_id, workspace_id
    )

    request = dataform_v1beta1.FetchFileDiffRequest(
        workspace=workspace,
        path=path,
    )

    try:
        response = client.fetch_file_diff(request=request)
        print(f"File diff for {path}:\n{response.formatted_diff}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to fetch file diff for project_id={project_id} "
            f"location_id={location_id} repository_id={repository_id} "
            f"workspace_id={workspace_id} path={path}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataform_fetch_file_diff]