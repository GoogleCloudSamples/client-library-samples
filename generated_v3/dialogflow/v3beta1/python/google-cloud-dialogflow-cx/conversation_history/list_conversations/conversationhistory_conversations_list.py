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

# [START dialogflow_v3beta1_conversationhistory_conversations_list]
import sys

import google.api_core.exceptions
from google.cloud import dialogflowcx_v3beta1


def list_conversations(project_id: str, location_id: str, agent_id: str) -> None:
    """Lists conversations for a Dialogflow CX agent.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location of the Dialogflow CX agent (for example, 'global' or 'us-central1').
        agent_id: The unique identifier of the Dialogflow CX agent. This is a server-generated UUID from an existing agent.
    """
    if location_id != "global":
        api_endpoint = f"{location_id}-dialogflow.googleapis.com"
        client_options = {"api_endpoint": api_endpoint}
        client = dialogflowcx_v3beta1.ConversationHistoryClient(
            client_options=client_options
        )
    else:
        client = dialogflowcx_v3beta1.ConversationHistoryClient()

    parent = f"projects/{project_id}/locations/{location_id}/agents/{agent_id}"

    request = dialogflowcx_v3beta1.ListConversationsRequest(
        parent=parent,
    )

    try:
        response = client.list_conversations(request=request)
        count = 0
        for conversation in response:
            print(f"Conversation: {conversation.name}")
            count += 1
        if count == 0:
            print("No conversations found.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the agent exists and that the project, location, and agent IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListConversations request failed for agent {agent_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END dialogflow_v3beta1_conversationhistory_conversations_list]