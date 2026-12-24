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

# [START dataform_v1beta1_dataform_compilationresult_get]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1beta1

client = dataform_v1beta1.DataformClient()


def get_compilation_result(
    project_id: str,
    location_id: str,
    repository_id: str,
    compilation_result_id: str,
) -> None:
    """Retrieves a Dataform compilation result.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region (for example, us-central1).
        repository_id: The ID of the Dataform repository.
        compilation_result_id: The server-generated ID of the Dataform compilation result.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/repositories/"
        f"{repository_id}/compilationResults/{compilation_result_id}"
    )

    try:
        request = dataform_v1beta1.GetCompilationResultRequest(name=name)
        response = client.get_compilation_result(request=request)
        print(f"Retrieved compilation result: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the compilation result exists and the identifier is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: GetCompilationResult request failed for compilation result {compilation_result_id} in repository {repository_id}, location {location_id}, project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END dataform_v1beta1_dataform_compilationresult_get]