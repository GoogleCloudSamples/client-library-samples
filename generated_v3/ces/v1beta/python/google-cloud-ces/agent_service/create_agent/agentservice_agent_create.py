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

# [START ces_v1beta_agentservice_agent_create]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def create_agent(
    project_id: str, location_id: str, app_id: str, agent_id: str
) -> None:
    """Creates a new agent in a Customer Engagement Suite app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us' or 'eu').
        app_id: The ID of the existing CES App in which to create the agent.
        agent_id: The caller-chosen unique identifier for the new agent.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    agent = ces_v1beta.Agent(
        display_name="Example Agent",
        description="Processes customer inquiries and provides automated responses.",
    )

    request = ces_v1beta.CreateAgentRequest(
        parent=parent,
        agent_id=agent_id,
        agent=agent,
    )

    try:
        response = client.create_agent(request=request)
        print(f"Created agent: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create agent {agent_id} in project {project_id}, "
            f"location {location_id}, app {app_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END ces_v1beta_agentservice_agent_create]