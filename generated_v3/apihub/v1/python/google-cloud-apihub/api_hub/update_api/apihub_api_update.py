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

# [START apihub_v1_apihub_api_update]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1
from google.protobuf import field_mask_pb2

client = apihub_v1.ApiHubClient(transport="rest")


def update_api(project_id: str, location_id: str, api_id: str) -> None:
    """Updates an API resource in API Hub.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) where the API is hosted (for example, 'us-central1').
        api_id: The ID of the API to update. This identifier is caller-chosen or system-generated when created; retrieve it from an existing API or ListApis response.
    """
    api = apihub_v1.Api(
        name=f"projects/{project_id}/locations/{location_id}/apis/{api_id}",
        description="Updated description for the API",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        response = client.update_api(api=api, update_mask=update_mask)
        print(f"Updated API: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update API {api_id} in project {project_id} location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_api_update]