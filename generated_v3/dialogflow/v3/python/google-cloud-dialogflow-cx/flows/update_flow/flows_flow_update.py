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

# [START dialogflow_v3_flows_flow_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3
from google.protobuf import field_mask_pb2

client = dialogflowcx_v3.FlowsClient()


def update_flow(
    project_id: str, location_id: str, agent_id: str, flow_id: str
) -> None:
    """Update a Dialogflow CX flow description.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the Dialogflow CX agent (for example, 'global' or 'us-central1').
        agent_id: The ID of the Dialogflow CX agent.
        flow_id: The ID of the flow to update.
    """
    if location_id.lower() != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        flow_client = dialogflowcx_v3.FlowsClient(
            client_options={"api_endpoint": api_endpoint}
        )
    else:
        flow_client = client

    flow = dialogflowcx_v3.Flow(
        name=f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/flows/{flow_id}",
        description="Updated flow description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        response = flow_client.update_flow(flow=flow, update_mask=update_mask)
        print(f"Flow updated: {response.name}")
        print(f"Display name: {response.display_name}")
        print(f"Updated description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update flow {flow_id} in agent {agent_id} "
            f"(project={project_id}, location={location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_flows_flow_update]