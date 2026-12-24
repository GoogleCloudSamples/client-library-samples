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

# [START dataform_v1beta1_dataform_make_directory]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1

client = dataform_v1beta1.DataformClient()


def make_directory(
    project_id: str,
    location_id: str,
    repository_id: str,
    workspace_id: str,
    path: str,
) -> None:
    """Creates a directory within a Dataform workspace.

    Args:
        project_id: The Google Cloud project ID containing the Dataform repository.
        location_id: The Google Cloud region where the Dataform resources reside (for example, 'us-central1').
        repository_id: The ID of the Dataform repository containing the workspace.
        workspace_id: The ID of the Dataform workspace in which to create the directory.
        path: The directory's full path including directory name, relative to the workspace root.
    """
    workspace = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/workspaces/{workspace_id}"
    )

    request = dataform_v1beta1.MakeDirectoryRequest(
        workspace=workspace,
        path=path,
    )

    try:
        client.make_directory(request=request)
        print(f"Created directory: {path}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create directory {path} in project {project_id}, "
            f"location {location_id}, repository {repository_id}, workspace {workspace_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END dataform_v1beta1_dataform_make_directory]