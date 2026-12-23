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

# [START apihub_v1_apihub_externalapi_update]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1
from google.protobuf import field_mask_pb2

client = apihub_v1.ApiHubClient(transport="rest")


def update_external_api(project_id: str, location_id: str, external_api_id: str) -> None:
    """Update an external API resource in API hub.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        external_api_id: The ID of the external API to update.
    """
    external_api = apihub_v1.ExternalApi(
        name=f"projects/{project_id}/locations/{location_id}/externalApis/{external_api_id}",
        display_name="Updated External API Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_external_api(
            external_api=external_api,
            update_mask=update_mask,
        )
        print(f"Creation date: {response.create_time}")
        print(f"Display name: {response.display_name}")
        print(f"Resource ID: {response.name}")
        print(f"Update time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update external API {external_api_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_externalapi_update]