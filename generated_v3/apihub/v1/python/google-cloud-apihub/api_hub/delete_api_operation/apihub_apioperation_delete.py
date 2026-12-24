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

# [START apihub_v1_apihub_apioperation_delete]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubClient(transport="rest")


def delete_api_operation(
    project_id: str,
    location_id: str,
    api_id: str,
    version_id: str,
    operation_id: str,
) -> None:
    """Deletes an API operation from API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        api_id: ID of the Api (for example, 'example-api-id')
        version_id: ID of the Version (for example, 'example-version-id')
        operation_id: ID of the Operation (for example, 'example-operation-id')
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/apis/{api_id}/"
        f"versions/{version_id}/operations/{operation_id}"
    )

    request = apihub_v1.DeleteApiOperationRequest(
        name=name,
    )

    try:
        client.delete_api_operation(request=request)
        print(f"Deleted API operation: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete API operation (project_id={project_id}, "
            f"location_id={location_id}, api_id={api_id}, "
            f"version_id={version_id}, operation_id={operation_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_apioperation_delete]