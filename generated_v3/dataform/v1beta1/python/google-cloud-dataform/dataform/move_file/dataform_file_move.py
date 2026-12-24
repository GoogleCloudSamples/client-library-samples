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

# [START dataform_move_file]
import sys

from google.api_core import exceptions
from google.cloud import dataform_v1beta1


def move_file(
    project_id: str,
    location_id: str,
    repository_id: str,
    workspace_id: str,
    new_path: str,
    path: str,
) -> None:
    """Moves a file within a Dataform workspace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the Dataform repository.
        repository_id: The ID of the Dataform repository.
        workspace_id: The ID of the Dataform workspace.
        new_path: The file's new path including filename, relative to the workspace root.
        path: The file's full path including filename, relative to the workspace root.
    """
    client = dataform_v1beta1.DataformClient()

    workspace = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/workspaces/{workspace_id}"
    )

    request = dataform_v1beta1.MoveFileRequest(
        workspace=workspace,
        path=path,
        new_path=new_path,
    )

    try:
        client.move_file(request=request)
        print(f"Moved file from {path} to {new_path}.")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to move file in project={project_id} "
            f"location={location_id} repository={repository_id} "
            f"workspace={workspace_id} path={path} new_path={new_path}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataform_move_file]