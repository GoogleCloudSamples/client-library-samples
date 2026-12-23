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

# [START dialogflow_v3beta1_intents_export_intents]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1

client = dialogflowcx_v3beta1.IntentsClient()


def export_intents(project_id: str, location_id: str, agent_id: str, intent_id: str) -> None:
    """Use the export_intents method

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Dialogflow CX agent is located (for example, 'global' or 'us-central1').
        agent_id: The server-generated ID of the Dialogflow CX agent. Read it from an existing agent, for example via Agents.ListAgents.
        intent_id: The server-generated ID of the intent to export. Read it from an existing intent, for example via Intents.ListIntents.
    """
    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"
    intents = [
        f"projects/{project_id}/locations/{location_id}/agents/{agent_id}/intents/{intent_id}"
    ]
    intents_content_inline = True

    intents_client = (
        dialogflowcx_v3beta1.IntentsClient(
            client_options={"api_endpoint": f"{location_id}-dialogflow.googleapis.com"}
        )
        if location_id != "global"
        else client
    )

    request = dialogflowcx_v3beta1.ExportIntentsRequest(
        parent=parent,
        intents=intents,
        intents_content_inline=intents_content_inline,
    )

    try:
        operation = intents_client.export_intents(request=request)
        response = operation.result()
        print(f"Export completed. Content size: {len(response.intents_content.content)} bytes")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: export_intents failed for project_id={project_id} location_id={location_id} agent_id={agent_id} intent_id={intent_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dialogflow_v3beta1_intents_export_intents]