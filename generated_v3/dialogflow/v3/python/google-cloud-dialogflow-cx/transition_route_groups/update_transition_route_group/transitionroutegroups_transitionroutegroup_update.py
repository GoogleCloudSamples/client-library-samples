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

# [START dialogflow_v3_transitionroutegroups_transitionroutegroup_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3
from google.protobuf import field_mask_pb2

client = dialogflowcx_v3.TransitionRouteGroupsClient()


def update_transition_route_group(
    project_id: str,
    location_id: str,
    agent_id: str,
    flow_id: str,
    transition_route_group_id: str,
) -> None:
    """Use the update_transition_route_group method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The region or location ID where the Dialogflow CX agent is located.
        agent_id: The unique identifier of the Dialogflow CX agent.
        flow_id: The unique identifier of the flow containing the transition route group.
        transition_route_group_id: The unique identifier of the transition route group to update.
    """
    transition_route_group = dialogflowcx_v3.TransitionRouteGroup(
        name=(
            f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
            f"flows/{flow_id}/transitionRouteGroups/{transition_route_group_id}"
        ),
        display_name="updated-route-group",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        # Non-global locations require an explicit regional API endpoint.
        if location_id != "global":
            regional_client = dialogflowcx_v3.TransitionRouteGroupsClient(
                client_options={
                    "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
                }
            )
        else:
            regional_client = client

        response = regional_client.update_transition_route_group(
            transition_route_group=transition_route_group,
            update_mask=update_mask,
        )
        print(f"Updated transition route group: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the flow and transition route group exist and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateTransitionRouteGroup request failed for transition route group "
            f"{transition_route_group_id} in flow {flow_id}, agent {agent_id}, "
            f"location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_transitionroutegroups_transitionroutegroup_update]