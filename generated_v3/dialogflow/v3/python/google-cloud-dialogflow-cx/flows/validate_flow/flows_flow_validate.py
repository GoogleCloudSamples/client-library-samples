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

# [START dialogflow_v3_flows_validate_flow]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.FlowsClient()


def validate_flow(
    project_id: str, location_id: str, agent_id: str, flow_id: str
) -> None:
    """Validates the specified flow and returns any validation messages.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the Dialogflow CX agent.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        flow_id: The server-generated ID of the flow to validate, or the default start flow ID with all zeros.
    """
    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/flows/{flow_id}"

    # Dialogflow CX regional locations require setting the regional endpoint.
    flow_client = (
        dialogflowcx_v3.FlowsClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
        if location_id != "global"
        else client
    )

    request = dialogflowcx_v3.ValidateFlowRequest(
        name=name,
    )

    try:
        response = flow_client.validate_flow(request=request)
        print(f"Validated flow: {response.name}")
        print(f"Validation messages count: {len(response.validation_messages)}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the flow exists and the flow ID, agent ID, and location are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ValidateFlow request failed for flow {flow_id} in agent {agent_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_flows_validate_flow]