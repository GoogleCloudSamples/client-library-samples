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

# [START apihub_v1_apihub_apioperation_create]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubClient(transport="rest")


def create_api_operation(
    project_id: str,
    location_id: str,
    api_id: str,
    version_id: str,
    api_operation_id: str,
) -> None:
    """Creates an API operation in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        api_id: ID of the Api (for example, 'example-api-id').
        version_id: ID of the Version (for example, 'example-version-id').
        api_operation_id: The ID to use for the API operation resource (for example, 'example-api-operation-id'). If not provided, the service generates an ID. Valid characters are /[a-z][A-Z][0-9]-_/ and length must be between 4 and 500 characters.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apis/{api_id}/versions/{version_id}"

    path = apihub_v1.Path(path="/users")
    http_operation = apihub_v1.HttpOperation(
        path=path,
        method=apihub_v1.HttpOperation.Method.GET,
    )
    details = apihub_v1.OperationDetails(http_operation=http_operation)
    api_operation = apihub_v1.ApiOperation(details=details)

    try:
        response = client.create_api_operation(
            parent=parent,
            api_operation_id=api_operation_id,
            api_operation=api_operation,
        )
        print(f"Created API operation: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create API operation '{api_operation_id}' in project '{project_id}', location '{location_id}', api '{api_id}', version '{version_id}': {e}",
            file=sys.stderr,
        )
        raise


# [END apihub_v1_apihub_apioperation_create]