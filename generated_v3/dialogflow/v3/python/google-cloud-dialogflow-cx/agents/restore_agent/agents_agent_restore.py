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

# [START dialogflow_v3_agents_restore_agent]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.AgentsClient()


def restore_agent(project_id: str, location_id: str, agent_id: str) -> None:
    """Restores a Dialogflow CX agent from binary archive content.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the existing Dialogflow CX agent to restore into.
    """
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    agents_client = (
        dialogflowcx_v3.AgentsClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
        if location_id != "global"
        else client
    )

    try:
        # Export the agent archive to obtain valid binary content for restoration.
        export_request = dialogflowcx_v3.ExportAgentRequest(name=name)
        export_operation = agents_client.export_agent(request=export_request)
        agent_content = export_operation.result().agent_content

        request = dialogflowcx_v3.RestoreAgentRequest(
            name=name,
            agent_content=agent_content,
        )

        operation = agents_client.restore_agent(request=request)
        operation.result()
        print(f"Agent restored successfully: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the agent exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: RestoreAgent operation failed for agent {agent_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_agents_restore_agent]