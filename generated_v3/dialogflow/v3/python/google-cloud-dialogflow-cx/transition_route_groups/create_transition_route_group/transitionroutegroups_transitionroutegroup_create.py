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

# [START dialogflow_v3_transitionroutegroups_transitionroutegroup_create]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def create_transition_route_group(
    project_id: str, location_id: str, agent_id: str, flow_id: str
) -> None:
    """Creates a transition route group in a Dialogflow CX flow.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent.
        flow_id: The server-generated ID of the Dialogflow CX flow.
    """
    client_options = None
    if location_id != "global":
        client_options = ClientOptions(
            api_endpoint=f"{location_id}-dialogflow.googleapis.com"
        )
    client = dialogflowcx_v3.TransitionRouteGroupsClient(client_options=client_options)

    parent = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
        f"/flows/{flow_id}"
    )
    transition_route_group = dialogflowcx_v3.TransitionRouteGroup(
        display_name="example-route-group"
    )

    try:
        response = client.create_transition_route_group(
            parent=parent,
            transition_route_group=transition_route_group,
        )
        print(f"Created transition route group: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check that the resource does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent resource exists and the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateTransitionRouteGroup request failed for flow {flow_id} "
            f"in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_transitionroutegroups_transitionroutegroup_create]