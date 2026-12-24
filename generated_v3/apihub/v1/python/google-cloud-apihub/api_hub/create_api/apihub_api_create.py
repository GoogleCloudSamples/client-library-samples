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

# [START apihub_v1_apihub_api_create]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1

client = apihub_v1.ApiHubClient(transport="rest")


def create_api(project_id: str, location_id: str) -> None:
    """Creates an API resource in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    api_id = "example-api-id"
    api = apihub_v1.Api(
        display_name="Example API",
        description="Documentation and metadata for the Example API resource.",
    )

    try:
        response = client.create_api(
            parent=parent,
            api=api,
            api_id=api_id,
        )
        print(f"Created API resource: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create API resource in project={project_id} location={location_id} api_id={api_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_api_create]