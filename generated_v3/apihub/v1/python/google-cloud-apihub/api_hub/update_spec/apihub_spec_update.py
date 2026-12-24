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

# [START apihub_v1_apihub_spec_update]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1
from google.protobuf import field_mask_pb2


def update_spec(
    project_id: str,
    location_id: str,
    api_id: str,
    version_id: str,
    spec_id: str,
) -> None:
    """Updates the display name of a spec resource in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        api_id: ID of the parent API resource (for example, 'example-api-id'). Must be 4-500 characters consisting of letters, digits, underscores, or hyphens.
        version_id: ID of the parent API version (for example, 'example-version-id'). Must be 4-500 characters consisting of letters, digits, underscores, or hyphens.
        spec_id: ID of the Spec resource to update (for example, 'example-spec-id'). Must be 4-500 characters consisting of letters, digits, underscores, or hyphens.
    """
    client = apihub_v1.ApiHubClient(transport="rest")

    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])
    spec = apihub_v1.Spec(
        name=f"projects/{project_id}/locations/{location_id}/apis/{api_id}/versions/{version_id}/specs/{spec_id}",
        display_name="Updated Spec Display Name",
    )

    try:
        response = client.update_spec(
            spec=spec,
            update_mask=update_mask,
        )
        print(f"Updated spec: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update spec {spec_id} in project {project_id}, "
            f"location {location_id}, api {api_id}, version {version_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_spec_update]