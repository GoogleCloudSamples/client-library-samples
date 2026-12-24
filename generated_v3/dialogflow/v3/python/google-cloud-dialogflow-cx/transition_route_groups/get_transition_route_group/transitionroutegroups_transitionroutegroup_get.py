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

# [START dialogflow_v3_transitionroutegroups_transitionroutegroup_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.TransitionRouteGroupsClient()


def get_transition_route_group(
    project_id: str,
    location_id: str,
    agent_id: str,
    flow_id: str,
    transition_route_group_id: str,
) -> None:
    """Use the get_transition_route_group method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent. Read it from an existing agent.
        flow_id: The server-generated ID of the flow. Read it from an existing flow.
        transition_route_group_id: The server-generated ID of the transition route group. Read it from an existing transition route group.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"flows/{flow_id}/transitionRouteGroups/{transition_route_group_id}"
    )

    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        target_client = dialogflowcx_v3.TransitionRouteGroupsClient(
            client_options=client_options
        )
    else:
        target_client = client

    request = dialogflowcx_v3.GetTransitionRouteGroupRequest(name=name)

    try:
        response = target_client.get_transition_route_group(request=request)
        print(f"Retrieved transition route group: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: GetTransitionRouteGroup request failed for transition route "
            f"group {transition_route_group_id} in project {project_id} and "
            f"location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_transitionroutegroups_transitionroutegroup_get]