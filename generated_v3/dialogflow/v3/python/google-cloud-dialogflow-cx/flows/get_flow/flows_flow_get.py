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

# [START dialogflow_v3_flows_flow_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def get_flow(project_id: str, location_id: str, agent_id: str, flow_id: str) -> None:
    """Retrieves a Dialogflow CX flow.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        flow_id: The server-generated ID of the flow to retrieve, or 00000000-0000-0000-0000-000000000000 for the default start flow.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3.FlowsClient(client_options=client_options)

    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/flows/{flow_id}"

    request = dialogflowcx_v3.GetFlowRequest(name=name)

    try:
        response = client.get_flow(request=request)
        print(f"Flow display name: {response.display_name}")
        print(f"Flow resource name: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetFlow request failed for flow {flow_id} in agent {agent_id}, "
            f"location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_flows_flow_get]