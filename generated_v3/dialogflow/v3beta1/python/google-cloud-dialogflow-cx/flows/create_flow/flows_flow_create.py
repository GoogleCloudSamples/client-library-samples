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

# [START dialogflow_v3beta1_flows_flow_create]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.FlowsClient()


def create_flow(project_id: str, location_id: str, agent_id: str) -> None:
    """Create a flow in a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Dialogflow CX agent is located (for example, 'us-central1' or 'global').
        agent_id: The server-generated ID of the Dialogflow CX agent (for example, '12345678-abcd-1234-abcd-1234567890ab').
    """
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        flow_client = dialogflowcx_v3beta1.FlowsClient(client_options=client_options)
    else:
        flow_client = client

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    flow = dialogflowcx_v3beta1.Flow(
        display_name="example-flow",
        description="Example flow created for handling conversation paths.",
    )

    try:
        response = flow_client.create_flow(parent=parent, flow=flow)
        print(f"Flow created: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as exception:
        print(
            f"error: failed to create flow (project_id={project_id}, location_id={location_id}, agent_id={agent_id}): {exception}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_flows_flow_create]