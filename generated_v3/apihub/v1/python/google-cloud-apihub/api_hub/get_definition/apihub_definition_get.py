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

# [START apihub_v1_apihub_definition_get]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubClient(transport="rest")


def get_definition(
    project_id: str,
    location_id: str,
    api_id: str,
    version_id: str,
    definition_id: str,
) -> None:
    """Retrieve a schema definition from API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        api_id: The ID of the API resource (for example, 'example-api-id').
        version_id: The ID of the API version (for example, 'example-version-id').
        definition_id: The ID of the Definition (for example, 'example-definition-id').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/apis/{api_id}/"
        f"versions/{version_id}/definitions/{definition_id}"
    )

    request = apihub_v1.GetDefinitionRequest(name=name)

    try:
        response = client.get_definition(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Spec: {response.spec}")
        print(f"Update Time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: get_definition failed for project_id={project_id} "
            f"location_id={location_id} api_id={api_id} "
            f"version_id={version_id} definition_id={definition_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_definition_get]