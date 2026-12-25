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

# [START dialogflow_v3_flows_train_flow]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def train_flow(project_id: str, location_id: str, agent_id: str, flow_id: str) -> None:
    """Trains a Dialogflow CX flow in the draft environment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        agent_id: Server-generated ID of the Dialogflow CX agent.
        flow_id: Server-generated ID of the flow, or '00000000-0000-0000-0000-000000000000' for the default start flow.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    flows_client = dialogflowcx_v3.FlowsClient(client_options=client_options)

    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/flows/{flow_id}"

    request = dialogflowcx_v3.TrainFlowRequest(
        name=name,
    )

    try:
        operation = flows_client.train_flow(request=request)
        operation.result()
        print(f"Flow trained successfully: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to train flow project_id={project_id} location_id={location_id} agent_id={agent_id} flow_id={flow_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_flows_train_flow]