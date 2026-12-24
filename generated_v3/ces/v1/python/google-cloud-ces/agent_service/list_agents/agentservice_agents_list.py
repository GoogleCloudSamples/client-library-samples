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

# [START ces_v1_agentservice_agents_list]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1


def list_agents(project_id: str, location_id: str, app_id: str) -> None:
    """List agents in a Customer Engagement Suite app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID hosting the parent app.
        app_id: The ID of the app whose agents are to be listed.
    """
    client = ces_v1.AgentServiceClient()
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    request = ces_v1.ListAgentsRequest(parent=parent)

    try:
        response = client.list_agents(request=request)
        for agent in response:
            print(f"Agent name: {agent.name}")
            print(f"Create time: {agent.create_time}")
            print(f"Display name: {agent.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list agents for project={project_id}, "
            f"location={location_id}, app={app_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END ces_v1_agentservice_agents_list]