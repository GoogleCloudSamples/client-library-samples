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

# [START dialogflow_v3beta1_intents_intents_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def list_intents(project_id: str, location_id: str, agent_id: str) -> None:
    """Lists intents for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located.
        agent_id: The server-generated unique identifier of the Dialogflow CX agent.
    """
    api_endpoint = (
        f"{location_id}-dialogflow.googleapis.com"
        if location_id and location_id != "global"
        else "dialogflow.googleapis.com"
    )
    client = dialogflowcx_v3beta1.IntentsClient(
        client_options={"api_endpoint": api_endpoint}
    )

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    request = dialogflowcx_v3beta1.ListIntentsRequest(
        parent=parent,
    )

    try:
        response = client.list_intents(request=request)
        for intent in response:
            print(f"Intent display name: {intent.display_name}")
            print(f"Intent resource name: {intent.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: list_intents failed for project_id={project_id} "
            f"location_id={location_id} agent_id={agent_id}: {error.message}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_intents_intents_list]