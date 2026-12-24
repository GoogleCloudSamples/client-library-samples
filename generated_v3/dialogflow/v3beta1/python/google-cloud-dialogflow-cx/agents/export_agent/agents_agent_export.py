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

# [START dialogflow_v3beta1_agents_export_agent]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.AgentsClient()


def export_agent(project_id: str, location_id: str, agent_id: str) -> None:
    """Exports a Dialogflow CX agent as raw bytes.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the agent is hosted, such as 'global' or 'us-central1'.
        agent_id: The server-generated ID of the Dialogflow CX agent.
    """
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    if location_id != "global":
        agent_client = dialogflowcx_v3beta1.AgentsClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
    else:
        agent_client = client

    request = dialogflowcx_v3beta1.ExportAgentRequest(
        name=name,
    )

    try:
        operation = agent_client.export_agent(request=request)
        response = operation.result()
        print(
            f"Exported agent successfully. Content size: {len(response.agent_content)} bytes"
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the agent exists and the project, location, and agent IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ExportAgent request failed for agent {agent_id} at location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_agents_export_agent]