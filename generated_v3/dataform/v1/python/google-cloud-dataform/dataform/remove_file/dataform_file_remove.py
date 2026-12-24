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

# [START dataform_v1_dataform_remove_file]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1

client = dataform_v1.DataformClient()


def remove_file(project_id: str, location_id: str, repository_id: str, workspace_id: str) -> None:
    """Use the remove_file method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the Dataform repository.
        repository_id: The ID of the Dataform repository.
        workspace_id: The ID of the Dataform workspace.
    """
    path = "definitions/test.sql"
    workspace = (
        f"projects/{project_id}/locations/{location_id}/repositories/"
        f"{repository_id}/workspaces/{workspace_id}"
    )

    request = dataform_v1.RemoveFileRequest(
        workspace=workspace,
        path=path,
    )

    try:
        client.remove_file(request=request)
        print(f"Removed file {path} from workspace {workspace_id}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the workspace and file exist and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: RemoveFile request failed for workspace {workspace_id} in "
            f"repository {repository_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1_dataform_remove_file]