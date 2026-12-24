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

# [START apihub_v1_apihubcurate_curation_update]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1
from google.protobuf import field_mask_pb2

client = apihub_v1.ApiHubCurateClient(transport="rest")


def update_curation(project_id: str, location_id: str, curation_id: str) -> None:
    """Updates an existing curation resource in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or location where the curation is hosted (for example, 'us-central1').
        curation_id: The identifier of the existing curation resource to update (for example, 'example-curation'). Must be 4 to 500 characters containing letters, numbers, hyphens, or underscores.
    """
    curation = apihub_v1.Curation(
        name=f"projects/{project_id}/locations/{location_id}/curations/{curation_id}",
        description="Updated curation description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        response = client.update_curation(
            curation=curation,
            update_mask=update_mask,
        )
        print(f"Updated curation: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Display Name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update curation {curation_id} in "
            f"project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihubcurate_curation_update]