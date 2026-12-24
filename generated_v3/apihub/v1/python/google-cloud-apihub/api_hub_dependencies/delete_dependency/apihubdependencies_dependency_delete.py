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

# [START apihub_v1_apihubdependencies_dependency_delete]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubDependenciesClient(transport="rest")


def delete_dependency(project_id: str, location_id: str, dependency_id: str) -> None:
    """Deletes a dependency from API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the API Hub instance is hosted (for example, 'global').
        dependency_id: The ID of the dependency to delete (for example, 'example-dependency-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/dependencies/{dependency_id}"

    request = apihub_v1.DeleteDependencyRequest(name=name)

    try:
        client.delete_dependency(request=request)
        print(f"Deleted dependency: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete dependency {dependency_id} in projects/{project_id}/locations/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihubdependencies_dependency_delete]