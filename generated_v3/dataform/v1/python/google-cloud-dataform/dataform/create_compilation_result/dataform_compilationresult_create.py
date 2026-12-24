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

# [START dataform_v1_dataform_compilationresult_create]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1

client = dataform_v1.DataformClient()


def create_compilation_result(
    project_id: str, location_id: str, repository_id: str
) -> None:
    """Creates a Dataform compilation result for a repository.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project').
        location_id: The Google Cloud region where the Dataform repository is
          located (for example, 'us-central1').
        repository_id: The ID of the Dataform repository (for example,
          'example-repo').
    """
    compilation_result = dataform_v1.CompilationResult(
        git_commitish="main",
    )
    parent = (
        f"projects/{project_id}/locations/{location_id}/repositories/{repository_id}"
    )

    try:
        response = client.create_compilation_result(
            parent=parent,
            compilation_result=compilation_result,
        )
        print(f"Created compilation result: {response.name}")
    except google.api_core.exceptions.NotFound as err:
        print(
            "Error: Check that the parent repository exists and the commit-ish reference is valid: "
            f"{err}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"Error: CreateCompilationResult failed for repository {repository_id} "
            f"in location {location_id} and project {project_id}: {err}",
            file=sys.stderr,
        )
# [END dataform_v1_dataform_compilationresult_create]