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

# [START dataform_v1beta1_dataform_workspace_get]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1

client = dataform_v1beta1.DataformClient()


def get_workspace(
    project_id: str, location_id: str, repository_id: str, workspace_id: str
) -> None:
    """Use the get_workspace method to retrieve a Dataform workspace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the Dataform repository is located.
        repository_id: The ID of the Dataform repository.
        workspace_id: The ID of the Dataform workspace to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}/workspaces/{workspace_id}"

    try:
        response = client.get_workspace(name=name)
        print(f"Retrieved workspace: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the workspace exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetWorkspace request failed for workspace {workspace_id} in repository {repository_id}, project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_workspace_get]