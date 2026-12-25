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

# [START apihub_v1_apihubdependencies_dependency_get]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubDependenciesClient(transport="rest")


def get_dependency(project_id: str, location_id: str, dependency_id: str) -> None:
    """Retrieves details of an existing dependency in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        dependency_id: The identifier of the Dependency resource (for example, 'example-dependency-id'). Sourced from a prior CreateDependency or ListDependencies response.
    """
    name = f"projects/{project_id}/locations/{location_id}/dependencies/{dependency_id}"

    try:
        response = client.get_dependency(name=name)
        print(f"Dependency retrieved: {response.name}")
        print(f"State: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve dependency {dependency_id} in "
            f"project={project_id} location={location_id}: {e.message}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihubdependencies_dependency_get]