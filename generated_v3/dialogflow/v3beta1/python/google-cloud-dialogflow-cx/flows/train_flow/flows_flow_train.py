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

# [START dialogflow_v3beta1_flows_train_flow]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def train_flow(project_id: str, location_id: str, agent_id: str, flow_id: str) -> None:
    """Trains the specified flow within a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or location where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX Agent, read from an existing Agent resource (for example, '00000000-0000-0000-0000-000000000000').
        flow_id: The server-generated ID of the flow to train, read from an existing Flow resource (for example, '00000000-0000-0000-0000-000000000000' for the default start flow).
    """
    client_options = None
    if location_id and location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    client = dialogflowcx_v3beta1.FlowsClient(client_options=client_options)
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/flows/{flow_id}"

    request = dialogflowcx_v3beta1.TrainFlowRequest(
        name=name,
    )

    try:
        operation = client.train_flow(request=request)
        print(f"Started flow training operation: {operation.operation.name}")

        # Wait for the long-running operation to complete.
        operation.result()
        print(f"Flow training completed successfully for: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to train flow '{flow_id}' in agent '{agent_id}' "
            f"(project_id={project_id}, location_id={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_flows_train_flow]