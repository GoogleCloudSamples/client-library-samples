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

# [START dialogflow_v3beta1_environments_environments_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.EnvironmentsClient()


def list_environments(project_id: str, location_id: str, agent_id: str) -> None:
    """List environments for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the Dialogflow CX agent is located.
        agent_id: The server-generated ID of the Dialogflow CX agent.
    """
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    # Dialogflow CX regional endpoints require custom client options.
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}

    environments_client = (
        dialogflowcx_v3beta1.EnvironmentsClient(client_options=client_options)
        if client_options
        else client
    )

    request = dialogflowcx_v3beta1.ListEnvironmentsRequest(parent=parent)

    try:
        response_pager = environments_client.list_environments(request=request)
        for environment in response_pager:
            print(f"Environment name: {environment.name}")
            print(f"Display name: {environment.display_name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListEnvironments request failed for agent {agent_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_environments_environments_list]