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

# [START apihub_v1_apihub_apioperations_list]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubClient(transport="rest")


def list_api_operations(
    project_id: str, location_id: str, api_id: str, version_id: str
) -> None:
    """Lists operations for a specific API version in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        api_id: ID of the Api (for example, 'example-api-id')
        version_id: ID of the Version (for example, 'example-version-id')
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/apis/{api_id}/versions/{version_id}"
    )

    request = apihub_v1.ListApiOperationsRequest(
        parent=parent,
    )

    try:
        response = client.list_api_operations(request=request)
        for operation in response:
            print(f"Operation name: {operation.name}")
            print(f"Create time: {operation.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: list_api_operations failed for project={project_id} "
            f"location={location_id} api={api_id} version={version_id}: {exc}",
            file=sys.stderr,
        )
        raise


# [END apihub_v1_apihub_apioperations_list]