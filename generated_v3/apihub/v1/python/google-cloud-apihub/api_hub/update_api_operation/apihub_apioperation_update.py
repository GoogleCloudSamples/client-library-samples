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

# [START apihub_v1_apihub_apioperation_update]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1
from google.protobuf import field_mask_pb2

client = apihub_v1.ApiHubClient(transport="rest")


def update_api_operation(
    project_id: str,
    location_id: str,
    api_id: str,
    version_id: str,
    operation_id: str,
) -> None:
    """Updates an API operation description in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        api_id: ID of the Api (for example, 'example-api-id')
        version_id: ID of the Version (for example, 'example-version-id')
        operation_id: ID of the Operation (for example, 'example-operation-id')
    """
    operation_name = (
        f"projects/{project_id}/locations/{location_id}/apis/{api_id}/"
        f"versions/{version_id}/operations/{operation_id}"
    )

    update_mask = field_mask_pb2.FieldMask(paths=["details.description"])
    api_operation = apihub_v1.ApiOperation(
        name=operation_name,
        details=apihub_v1.OperationDetails(
            description="Updated description for the API operation",
        ),
    )

    request = apihub_v1.UpdateApiOperationRequest(
        api_operation=api_operation,
        update_mask=update_mask,
    )

    try:
        response = client.update_api_operation(request=request)
        print(f"Updated API operation: {response.name}")
        print(f"Description: {response.details.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update API operation {operation_id} in "
            f"project {project_id}, location {location_id}, api {api_id}, "
            f"version {version_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_apioperation_update]