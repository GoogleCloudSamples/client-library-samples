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

# [START dialogflow_v3beta1_transitionroutegroups_transitionroutegroup_update]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1
from google.protobuf import field_mask_pb2


def update_transition_route_group(
    project_id: str,
    location_id: str,
    agent_id: str,
    flow_id: str,
    transition_route_group_id: str,
) -> None:
    """Updates an existing transition route group in Dialogflow CX.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region ID or 'global'.
        agent_id: The unique ID of the Dialogflow CX agent.
        flow_id: The unique ID of the flow containing the transition route group.
        transition_route_group_id: The unique ID of the transition route group to update.
    """
    # Dialogflow CX requires the regional API endpoint for non-global locations.
    client_options = None
    if location_id != "global":
        client_options = {
            "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
        }

    route_client = dialogflowcx_v3beta1.TransitionRouteGroupsClient(
        client_options=client_options
    )

    route_group_path = (
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/"
        f"flows/{flow_id}/transitionRouteGroups/{transition_route_group_id}"
    )

    transition_route_group = dialogflowcx_v3beta1.TransitionRouteGroup(
        name=route_group_path,
        display_name="example-updated-route-group",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = route_client.update_transition_route_group(
            transition_route_group=transition_route_group,
            update_mask=update_mask,
        )
        print(f"Updated transition route group: {response.name}")
        print(f"Updated display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update transition route group {transition_route_group_id} "
            f"(project={project_id}, location={location_id}, agent={agent_id}, flow={flow_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_transitionroutegroups_transitionroutegroup_update]