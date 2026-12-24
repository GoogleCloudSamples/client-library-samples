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

# [START dialogflow_v3beta1_flows_import_flow]
import sys

from google.api_core import exceptions
from google.cloud import dialogflowcx_v3beta1


def import_flow(project_id: str, location_id: str, agent_id: str) -> None:
    """Imports a flow into a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID where the Dialogflow CX agent resides.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent into which the flow is imported.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3beta1.FlowsClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    try:
        # Export the agent's default start flow to obtain valid flow content for the import operation.
        export_request = dialogflowcx_v3beta1.ExportFlowRequest(
            name=f"{parent}/flows/00000000-0000-0000-0000-000000000000"
        )
        export_operation = client.export_flow(request=export_request)
        flow_content = export_operation.result().flow_content

        request = dialogflowcx_v3beta1.ImportFlowRequest(
            parent=parent,
            flow_content=flow_content,
        )

        operation = client.import_flow(request=request)
        response = operation.result()
        print(f"Flow imported: {response.flow}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the agent exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: ImportFlow request failed for agent {agent_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_flows_import_flow]