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

# [START dataform_v1beta1_dataform_move_directory]
import sys

from google.api_core import exceptions
from google.cloud import dataform_v1beta1


def move_directory(
    project_id: str,
    location_id: str,
    repository_id: str,
    workspace_id: str,
    path: str,
    new_path: str,
) -> None:
    """Moves a directory within a Dataform workspace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the Dataform workspace.
        repository_id: The ID of the Dataform repository.
        workspace_id: The ID of the Dataform workspace.
        path: The relative path of the existing directory within the workspace.
        new_path: The target relative path for the directory within the workspace.
    """
    client = dataform_v1beta1.DataformClient()

    workspace = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/workspaces/{workspace_id}"
    )

    request = dataform_v1beta1.MoveDirectoryRequest(
        workspace=workspace,
        path=path,
        new_path=new_path,
    )

    try:
        client.move_directory(request=request)
        print(f"Moved directory from '{path}' to '{new_path}' in workspace: {workspace}")
    except exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to move directory '{path}' to '{new_path}' "
            f"(project_id={project_id}, location_id={location_id}, "
            f"repository_id={repository_id}, workspace_id={workspace_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END dataform_v1beta1_dataform_move_directory]