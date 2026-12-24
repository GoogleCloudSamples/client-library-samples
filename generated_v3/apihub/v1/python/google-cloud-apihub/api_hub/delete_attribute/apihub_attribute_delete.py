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

# [START apihub_v1_apihub_attribute_delete]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubClient(transport="rest")


def delete_attribute(project_id: str, location_id: str, attribute_id: str) -> None:
    """Delete a user-defined attribute from API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        attribute_id: ID of the user-defined attribute to delete (for example, 'example-attribute-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/attributes/{attribute_id}"

    try:
        client.delete_attribute(name=name)
        print(f"Deleted attribute: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete attribute {attribute_id} in projects/{project_id}/locations/{location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_attribute_delete]