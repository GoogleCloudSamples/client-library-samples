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

# [START apihub_v1_apihub_attribute_create]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubClient(transport="rest")


def create_attribute(project_id: str, location_id: str, attribute_id: str) -> None:
    """Creates a user-defined attribute in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        attribute_id: The ID to use for the attribute, which becomes the final component of
            the attribute resource name. Must be 4-500 characters, containing only letters, numbers,
            hyphens, and underscores.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    attribute = apihub_v1.Attribute(
        display_name="Department",
        scope=apihub_v1.Attribute.Scope.API,
        data_type=apihub_v1.Attribute.DataType.STRING,
        description="Department responsible for maintaining the API resource.",
    )

    try:
        response = client.create_attribute(
            parent=parent,
            attribute_id=attribute_id,
            attribute=attribute,
        )
        print(f"Created attribute: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Creation date: {response.create_time}")
        print(f"Data type: {response.data_type.name}")
        print(f"Definition type: {response.definition_type.name}")
        print(f"Scope: {response.scope.name}")
    except google.api_core.exceptions.AlreadyExists as exc:
        print(
            f"error: attribute '{attribute_id}' already exists in project '{project_id}' location '{location_id}': {exc.message}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create attribute '{attribute_id}' in project '{project_id}' location '{location_id}': {exc.message}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_attribute_create]