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

# [START ces_v1_agentservice_agent_delete]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1


def delete_agent(
    project_id: str, location_id: str, app_id: str, agent_id: str
) -> None:
    """Deletes an agent from a Customer Engagement Suite application.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the CES app.
        app_id: The ID of the parent CES application.
        agent_id: The ID of the agent to delete.
    """
    client = ces_v1.AgentServiceClient()
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/apps/{app_id}/agents/{agent_id}"
    )

    request = ces_v1.DeleteAgentRequest(name=name)

    try:
        client.delete_agent(request=request)
        print(f"Deleted agent: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete agent {agent_id} in app {app_id}, "
            f"location {location_id}, project {project_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_agent_delete]