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

# [START apihub_v1_apihub_attribute_update]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1
from google.protobuf import field_mask_pb2

client = apihub_v1.ApiHubClient(transport="rest")


def update_attribute(project_id: str, location_id: str, attribute_id: str) -> None:
    """Update a user-defined attribute in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        attribute_id: The identifier of the user-defined attribute to update (for example, 'example-attribute-id').
    """
    attribute = apihub_v1.Attribute(
        name=f"projects/{project_id}/locations/{location_id}/attributes/{attribute_id}",
        description="Updated description for the API Hub attribute.",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        response = client.update_attribute(
            attribute=attribute,
            update_mask=update_mask,
        )
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update attribute {attribute_id} in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_attribute_update]