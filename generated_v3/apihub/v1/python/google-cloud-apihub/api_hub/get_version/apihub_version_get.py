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

# [START apihub_v1_apihub_version_get]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1


def get_version(
    project_id: str, location_id: str, api_id: str, version_id: str
) -> None:
    """Retrieves an API version resource from API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        api_id: ID of the parent API resource (for example, 'example-api-id').
        version_id: ID of the API version to retrieve (for example, 'example-version-id').
    """
    client = apihub_v1.ApiHubClient(transport="rest")
    name = f"projects/{project_id}/locations/{location_id}/apis/{api_id}/versions/{version_id}"

    request = apihub_v1.GetVersionRequest(name=name)

    try:
        response = client.get_version(request=request)
        print(f"Create time: {response.create_time}")
        print(f"Display name: {response.display_name}")
        print(f"Version name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get version {version_id} for API {api_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_version_get]