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

# [START apihub_v1_apihub_externalapi_create]
import sys

from google.api_core import client_options
import google.api_core.exceptions
from google.cloud import apihub_v1


def create_external_api(
    project_id: str, location_id: str, external_api_id: str
) -> None:
    """Creates an external API in API Hub.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        external_api_id: The client-assigned identifier for the external API. Must
          be 4 to 500 characters, containing only letters, numbers, hyphens, and underscores.
    """
    options = client_options.ClientOptions(
        api_endpoint=f"apihub.{location_id}.rep.googleapis.com"
    )
    client = apihub_v1.ApiHubClient(
        transport="rest", client_options=options
    )
    parent = f"projects/{project_id}/locations/{location_id}"
    external_api = apihub_v1.ExternalApi(
        display_name="Example External API",
        description="External API managed outside Google Cloud",
        endpoints=["https://api.example.com"],
    )

    try:
        response = client.create_external_api(
            parent=parent,
            external_api_id=external_api_id,
            external_api=external_api,
        )
        print(f"Created external API: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Display name: {response.display_name}")
        print(f"Endpoints: {list(response.endpoints)}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create external API '{external_api_id}' in project '{project_id}' location '{location_id}': {exc.message}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihub_externalapi_create]