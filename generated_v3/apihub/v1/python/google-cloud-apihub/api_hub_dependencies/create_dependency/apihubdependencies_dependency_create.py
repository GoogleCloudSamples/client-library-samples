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

# [START apihub_v1_apihubdependencies_dependency_create]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1


def create_dependency(project_id: str, location_id: str, dependency_id: str) -> None:
    """Creates a dependency between API operations in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the service is located (for
          example, 'us-central1').
        dependency_id: The identifier for the dependency resource (for example,
          'example-dependency-id').
    """
    client = apihub_v1.ApiHubDependenciesClient(transport="rest")
    parent = f"projects/{project_id}/locations/{location_id}"

    consumer_entity = apihub_v1.DependencyEntityReference(
        operation_resource_name=(
            f"projects/{project_id}/locations/{location_id}/apis/"
            "example-consumer-api/versions/version-1/operations/example-consumer-op"
        )
    )
    supplier_entity = apihub_v1.DependencyEntityReference(
        operation_resource_name=(
            f"projects/{project_id}/locations/{location_id}/apis/"
            "example-supplier-api/versions/version-1/operations/example-supplier-op"
        )
    )
    dependency = apihub_v1.Dependency(
        consumer=consumer_entity,
        supplier=supplier_entity,
        description="Tracks dependency between consumer and supplier operations.",
    )

    try:
        response = client.create_dependency(
            parent=parent,
            dependency_id=dependency_id,
            dependency=dependency,
        )
        print(f"Created dependency: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Discovery Mode: {response.discovery_mode.name}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create dependency dependency_id={dependency_id} "
            f"in project_id={project_id} location_id={location_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END apihub_v1_apihubdependencies_dependency_create]