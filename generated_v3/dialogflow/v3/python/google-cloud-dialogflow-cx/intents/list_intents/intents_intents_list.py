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

# [START dialogflow_v3_intents_intents_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3

client = dialogflowcx_v3.IntentsClient()


def list_intents(project_id: str, location_id: str, agent_id: str) -> None:
    """Lists intents in the specified Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is
          located (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent, retrieved
          from an existing agent resource.
    """
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    if location_id != "global":
        intents_client = dialogflowcx_v3.IntentsClient(
            client_options={
                "api_endpoint": f"{location_id}-dialogflow.googleapis.com"
            }
        )
    else:
        intents_client = client

    request = dialogflowcx_v3.ListIntentsRequest(
        parent=parent,
    )

    try:
        response = intents_client.list_intents(request=request)
        for intent in response:
            print(f"Intent display name: {intent.display_name}")
            print(f"Intent resource name: {intent.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the agent exists and the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListIntents request failed for agent {agent_id} in project"
            f" {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3_intents_intents_list]