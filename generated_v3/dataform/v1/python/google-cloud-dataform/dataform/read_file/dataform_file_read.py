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

# [START dataform_v1_dataform_read_file]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1

client = dataform_v1.DataformClient()


def read_file(
    project_id: str,
    location_id: str,
    repository_id: str,
    workspace_id: str,
    path: str,
) -> None:
    """Reads the contents of a file within a Dataform workspace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the Dataform repository resides (for example, 'us-central1').
        repository_id: The identifier of the Dataform repository.
        workspace_id: The identifier of the Dataform workspace.
        path: The file path relative to the workspace root (for example, 'workflow_settings.yaml').
    """
    workspace = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/workspaces/{workspace_id}"
    )

    request = dataform_v1.ReadFileRequest(
        workspace=workspace,
        path=path,
    )

    try:
        response = client.read_file(request=request)
        print(f"Read file '{path}' successfully ({len(response.file_contents)} bytes):")
        print(response.file_contents.decode("utf-8", errors="replace"))
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to read file '{path}' in workspace '{workspace_id}' "
            f"(project_id={project_id}, location_id={location_id}, "
            f"repository_id={repository_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END dataform_v1_dataform_read_file]