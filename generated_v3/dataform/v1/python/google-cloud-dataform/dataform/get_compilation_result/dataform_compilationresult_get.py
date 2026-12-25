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

# [START dataform_v1_dataform_compilationresult_get]
import sys

import google.api_core.exceptions
from google.cloud import dataform_v1

client = dataform_v1.DataformClient()


def get_compilation_result(
    project_id: str,
    location_id: str,
    repository_id: str,
    compilation_result_id: str,
) -> None:
    """Retrieves a Dataform compilation result.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dataform repository is
          located (for example, 'us-central1').
        repository_id: The caller-chosen ID of the Dataform repository.
        compilation_result_id: The server-generated ID of the compilation result.
    """
    name = client.compilation_result_path(
        project_id, location_id, repository_id, compilation_result_id
    )

    try:
        response = client.get_compilation_result(name=name)
        print(f"Retrieved compilation result: {response.name}")
        print(f"Git commitish: {response.git_commitish}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve compilation result '{compilation_result_id}' "
            f"in project '{project_id}', location '{location_id}', "
            f"repository '{repository_id}': {error.message}",
            file=sys.stderr,
        )
        raise


# [END dataform_v1_dataform_compilationresult_get]