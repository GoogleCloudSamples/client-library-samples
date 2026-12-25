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

# [START dataform_v1beta1_dataform_remove_directory]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1

client = dataform_v1beta1.DataformClient()


def remove_directory(
    project_id: str, location_id: str, repository_id: str, workspace_id: str
) -> None:
    """Use the remove_directory method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dataform repository is located.
        repository_id: The ID of the Dataform repository.
        workspace_id: The ID of the Dataform workspace.
    """
    path = "example-directory"
    workspace = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}/workspaces/{workspace_id}"

    request = dataform_v1beta1.RemoveDirectoryRequest(
        workspace=workspace,
        path=path,
    )

    try:
        client.remove_directory(request=request)
        print(f"Removed directory '{path}' from workspace '{workspace_id}'.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: RemoveDirectory request failed for directory '{path}' in workspace '{workspace_id}' in repository '{repository_id}' in project '{project_id}' and location '{location_id}': {e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_remove_directory]