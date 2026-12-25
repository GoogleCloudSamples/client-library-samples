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

# [START dialogflow_v3_intents_intent_get]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3


def get_intent(
    project_id: str, location_id: str, agent_id: str, intent_id: str
) -> None:
    """Retrieves a Dialogflow CX intent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Dialogflow CX agent is located (for example, 'us-central1' or 'global').
        agent_id: The unique identifier of the Dialogflow CX agent.
        intent_id: The unique identifier of the intent to retrieve.
    """
    client_options = None
    if location_id != "global":
        client_options = {"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
    client = dialogflowcx_v3.IntentsClient(client_options=client_options)

    name = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/intents/{intent_id}"

    request = dialogflowcx_v3.GetIntentRequest(
        name=name,
    )

    try:
        response = client.get_intent(request=request)
        print(f"Retrieved intent: {response.display_name}")
        print(f"Resource name: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to retrieve intent {intent_id} in agent {agent_id} "
            f"(project={project_id}, location={location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3_intents_intent_get]