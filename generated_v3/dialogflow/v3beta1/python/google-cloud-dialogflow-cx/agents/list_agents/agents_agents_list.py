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

# [START dialogflow_v3beta1_agents_agents_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def list_agents(project_id: str, location_id: str) -> None:
    """List Dialogflow CX agents in a specified location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID where the agents reside.
    """
    client_options = None
    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        client_options = {"api_endpoint": api_endpoint}

    client = dialogflowcx_v3beta1.AgentsClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}"

    request = dialogflowcx_v3beta1.ListAgentsRequest(
        parent=parent,
    )

    try:
        response = client.list_agents(request=request)
        for agent in response:
            print(f"Agent display name: {agent.display_name}")
            print(f"Agent resource name: {agent.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the parent project and location exist and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListAgents request failed for location {location_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_agents_agents_list]