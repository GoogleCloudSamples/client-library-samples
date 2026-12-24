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

# [START ces_v1_agentservice_agent_create]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def create_agent(
    project_id: str, location_id: str, app_id: str, agent_id: str
) -> None:
    """Creates an agent in an application.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us').
        app_id: The ID of the parent application.
        agent_id: The caller-chosen ID to use for the agent.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"
    agent = ces_v1.Agent(
        display_name="Example Agent",
        description="Agent for handling customer inquiries.",
    )

    request = ces_v1.CreateAgentRequest(
        parent=parent,
        agent_id=agent_id,
        agent=agent,
    )

    try:
        response = client.create_agent(request=request)
        print(f"Created agent: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Create time: {response.create_time}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create agent {agent_id} in {parent}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_agent_create]