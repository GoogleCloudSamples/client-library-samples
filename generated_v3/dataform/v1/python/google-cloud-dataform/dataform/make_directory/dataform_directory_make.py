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

# [START dataform_v1_dataform_make_directory]
import sys

from google.api_core import exceptions
from google.cloud import dataform_v1

client = dataform_v1.DataformClient()


def make_directory(
    project_id: str, location_id: str, repository_id: str, workspace_id: str
) -> None:
    """Use the make_directory method to create a directory in a Dataform workspace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location of the Dataform repository.
        repository_id: The ID of the Dataform repository.
        workspace_id: The ID of the Dataform workspace.
    """
    workspace = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/workspaces/{workspace_id}"
    )
    path = "definitions/staging"

    request = dataform_v1.MakeDirectoryRequest(
        workspace=workspace,
        path=path,
    )

    try:
        client.make_directory(request=request)
        print(f"Successfully created directory '{path}' in workspace '{workspace_id}'.")
    except exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the target directory path does not already exist: {e}",
            file=sys.stderr,
        )
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the parent workspace and directory path exist and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: MakeDirectory request failed for directory '{path}' in workspace "
            f"'{workspace_id}', repository '{repository_id}', location '{location_id}', "
            f"project '{project_id}': {e}",
            file=sys.stderr,
        )
# [END dataform_v1_dataform_make_directory]