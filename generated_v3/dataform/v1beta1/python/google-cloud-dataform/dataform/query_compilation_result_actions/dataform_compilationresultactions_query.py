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

# [START dataform_v1beta1_dataform_query_compilation_result_actions]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1

client = dataform_v1beta1.DataformClient()


def query_compilation_result_actions(
    project_id: str,
    location_id: str,
    repository_id: str,
    compilation_result_id: str,
) -> None:
    """Queries compilation result actions in a Dataform repository.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the Dataform
          repository (for example, 'us-central1').
        repository_id: The caller-chosen ID of the Dataform repository.
        compilation_result_id: The server-generated ID of the compilation
          result. Read this from an existing CompilationResult resource.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"repositories/{repository_id}/compilationResults/{compilation_result_id}"
    )

    request = dataform_v1beta1.QueryCompilationResultActionsRequest(
        name=name,
    )

    try:
        response = client.query_compilation_result_actions(request=request)
        for action in response:
            print(f"Action target: {action.target.name}")
            print(f"File path: {action.file_path}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: query_compilation_result_actions failed for project_id={project_id} "
            f"location_id={location_id} repository_id={repository_id} "
            f"compilation_result_id={compilation_result_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dataform_v1beta1_dataform_query_compilation_result_actions]