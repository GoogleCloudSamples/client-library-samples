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

# [START apihub_v1_apihub_attribute_get]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubClient(transport="rest")


def get_attribute(project_id: str, location_id: str, attribute_id: str) -> None:
    """Retrieves an API Hub attribute by its resource ID.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location (region) where the ApiHub instance is hosted (for example, 'us-central1' or 'global').
        attribute_id: The ID of the attribute to retrieve (for example, 'system-team' or a user-defined attribute ID).
    """
    name = f"projects/{project_id}/locations/{location_id}/attributes/{attribute_id}"

    try:
        response = client.get_attribute(name=name)
        print(f"Attribute name: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Data type: {response.data_type.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get attribute {attribute_id} in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_attribute_get]