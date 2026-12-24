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

# [START apihub_v1_apihubcurate_curation_create]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1


def create_curation(project_id: str, location_id: str, curation_id: str) -> None:
    """Creates a curation resource in Google Cloud API Hub.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID where API Hub is provisioned
          (for example, 'us-central1').
        curation_id: The ID to use for the curation resource, which becomes the
          final component of the curation resource name.
    """
    client = apihub_v1.ApiHubCurateClient(transport="rest")

    parent = f"projects/{project_id}/locations/{location_id}"

    endpoint_details = apihub_v1.ApplicationIntegrationEndpointDetails(
        uri=f"https://integrations.googleapis.com/v1/projects/{project_id}/locations/{location_id}/integrations/example-integration:execute",
        trigger_id="api_trigger/example_trigger",
    )
    endpoint = apihub_v1.Endpoint(
        application_integration_endpoint_details=endpoint_details
    )
    curation = apihub_v1.Curation(
        display_name="Sample Curation",
        endpoint=endpoint,
    )

    try:
        response = client.create_curation(
            parent=parent,
            curation_id=curation_id,
            curation=curation,
        )
        print(f"Created curation: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create curation {curation_id} in project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END apihub_v1_apihubcurate_curation_create]