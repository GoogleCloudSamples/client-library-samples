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

# [START agentregistry_v1_agentregistry_endpoints_list]
import sys

import google.api_core.exceptions
from google.cloud import agentregistry_v1

client = agentregistry_v1.AgentRegistryClient()


def list_endpoints(project_id: str, location_id: str) -> None:
    """Lists endpoints in an Agent Registry location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = agentregistry_v1.ListEndpointsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_endpoints(request=request)
        for endpoint in page_result:
            print(f"Endpoint name: {endpoint.name}")
            print(f"Display name: {endpoint.display_name}")
            print(f"Create time: {endpoint.create_time}")
            print(f"Endpoint ID: {endpoint.endpoint_id}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: list_endpoints failed for project_id={project_id} location_id={location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END agentregistry_v1_agentregistry_endpoints_list]