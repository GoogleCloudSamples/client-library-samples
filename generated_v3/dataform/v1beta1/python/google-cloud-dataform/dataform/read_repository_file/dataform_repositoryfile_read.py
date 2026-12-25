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

# [START dataform_v1beta1_dataform_read_repository_file]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1

client = dataform_v1beta1.DataformClient()


def read_repository_file(project_id: str, location_id: str, repository_id: str) -> None:
    """Read the contents of a file in a Dataform repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) of the Dataform repository.
        repository_id: The ID of the Dataform repository.
    """
    path = "workflow_settings.yaml"
    name = f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"

    try:
        request = dataform_v1beta1.ReadRepositoryFileRequest(
            name=name,
            path=path,
        )
        response = client.read_repository_file(request=request)
        print(f"File contents for {path}:")
        print(response.contents.decode("utf-8"))
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the repository and file path exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ReadRepositoryFile request failed for file {path} in repository {repository_id} "
            f"in project {project_id} ({location_id}): {e}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_read_repository_file]