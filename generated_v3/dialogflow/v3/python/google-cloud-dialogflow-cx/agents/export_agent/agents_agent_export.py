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

# [START dialogflow_v3_agents_export_agent]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.AgentsClient()


def export_agent(project_id: str, location_id: str, agent_id: str) -> None:
    """Exports a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        agent_id: The server-generated ID of the agent (for example, 'example-agent-id')
    """
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    # Dialogflow CX regional endpoints require location-specific client options
    if location_id != "global":
        agent_client = dialogflowcx_v3.AgentsClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
    else:
        agent_client = client

    request = dialogflowcx_v3.ExportAgentRequest(
        name=name,
    )

    try:
        # ExportAgent initiates a long-running operation
        operation = agent_client.export_agent(request=request)
        response = operation.result()

        if response.agent_uri:
            print(f"Exported agent to Cloud Storage: {response.agent_uri}")
        else:
            print(
                f"Exported agent content size: {len(response.agent_content)} bytes"
            )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to export agent {agent_id} in project {project_id} "
            f"at location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_agents_export_agent]