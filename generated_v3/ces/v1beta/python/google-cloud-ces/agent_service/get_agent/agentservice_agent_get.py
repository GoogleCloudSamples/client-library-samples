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

# [START ces_v1beta_agentservice_agent_get]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def get_agent(project_id: str, location_id: str, app_id: str, agent_id: str) -> None:
    """Retrieves an agent from Customer Engagement Suite.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID (for example, 'us').
        app_id: The ID of the CES application containing the agent.
        agent_id: The ID of the agent to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/agents/{agent_id}"
    )

    request = ces_v1beta.GetAgentRequest(
        name=name,
    )

    try:
        response = client.get_agent(request=request)
        print(f"Retrieved agent: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get agent {agent_id} in app {app_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_agent_get]