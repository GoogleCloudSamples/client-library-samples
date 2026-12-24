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

# [START dialogflow_v3beta1_flows_flow_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1
from google.protobuf import field_mask_pb2


def update_flow(
    project_id: str, location_id: str, agent_id: str, flow_id: str
) -> None:
    """Updates a Dialogflow CX flow description.

    Args:
        project_id: The Google Cloud project ID containing the Dialogflow CX flow.
        location_id: The location/region of the Dialogflow CX agent (for example, 'global' or 'us-central1').
        agent_id: The unique identifier of the Dialogflow CX agent.
        flow_id: The unique identifier of the Dialogflow CX flow to update.
    """
    client_options = (
        {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        if location_id and location_id != "global"
        else None
    )
    client = dialogflowcx_v3beta1.FlowsClient(client_options=client_options)

    flow = dialogflowcx_v3beta1.Flow(
        name=f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/flows/{flow_id}",
        description="Updated flow description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        request = dialogflowcx_v3beta1.UpdateFlowRequest(
            flow=flow,
            update_mask=update_mask,
        )
        response = client.update_flow(request=request)
        print(f"Updated flow: {response.name}")
        print(f"Flow display name: {response.display_name}")
        print(f"Flow description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: update_flow failed for project_id={project_id} location_id={location_id} agent_id={agent_id} flow_id={flow_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END dialogflow_v3beta1_flows_flow_update]