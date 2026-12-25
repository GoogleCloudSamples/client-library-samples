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

# [START dialogflow_v3_agents_agents_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.AgentsClient()


def list_agents(project_id: str, location_id: str) -> None:
    """Lists Dialogflow CX agents in a specified project and location.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the agents are located (for example, 'global' or 'us-central1').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    # Dialogflow CX regional endpoints require specific client configuration.
    if location_id != "global":
        agents_client = dialogflowcx_v3.AgentsClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
    else:
        agents_client = client

    request = dialogflowcx_v3.ListAgentsRequest(
        parent=parent,
    )

    try:
        response = agents_client.list_agents(request=request)
        for agent in response:
            print(f"Agent Name: {agent.name}")
            print(f"Display Name: {agent.display_name}")
            print(f"Default Language Code: {agent.default_language_code}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list agents in project={project_id} location={location_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_agents_agents_list]