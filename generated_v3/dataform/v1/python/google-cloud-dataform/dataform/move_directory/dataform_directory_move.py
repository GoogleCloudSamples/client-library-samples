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

# [START dataform_v1_dataform_move_directory]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1

client = dataform_v1.DataformClient()


def move_directory(
    project_id: str, location_id: str, repository_id: str, workspace_id: str
) -> None:
    """Moves a directory within a Dataform workspace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) of the Dataform repository.
        repository_id: The ID of the Dataform repository.
        workspace_id: The ID of the Dataform workspace.
    """
    path = "example-dir"
    new_path = "example-moved-dir"
    workspace = client.workspace_path(
        project_id, location_id, repository_id, workspace_id
    )

    request = dataform_v1.MoveDirectoryRequest(
        workspace=workspace,
        path=path,
        new_path=new_path,
    )

    try:
        client.move_directory(request=request)
        print(f"Moved directory '{path}' to '{new_path}'.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the workspace and source directory exist and the path is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check that the target directory path does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: MoveDirectory request failed for workspace {workspace_id} in repository {repository_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1_dataform_move_directory]