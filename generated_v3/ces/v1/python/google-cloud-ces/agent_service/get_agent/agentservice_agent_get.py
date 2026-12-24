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

# [START ces_v1_agentservice_agent_get]
import sys

from google.api_core import exceptions
from google.cloud import ces_v1


def get_agent(project_id: str, location_id: str, app_id: str, agent_id: str) -> None:
    """Retrieves an existing agent resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, "us-central1").
        app_id: The ID of the parent app.
        agent_id: The ID of the agent to retrieve.
    """
    client = ces_v1.AgentServiceClient(transport="rest")

    name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/agents/{agent_id}"
    )

    request = ces_v1.GetAgentRequest(
        name=name,
    )

    try:
        response = client.get_agent(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve agent {agent_id} in app {app_id}, location {location_id}, project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_agent_get]