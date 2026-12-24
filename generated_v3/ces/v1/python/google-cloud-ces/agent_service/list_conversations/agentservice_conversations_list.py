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

# [START ces_v1_agentservice_conversations_list]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def list_conversations(project_id: str, location_id: str, app_id: str) -> None:
    """Lists conversations in a Customer Engagement Suite app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        app_id: The ID of the CES app to list conversations from.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    request = ces_v1.ListConversationsRequest(
        parent=parent,
    )

    try:
        response = client.list_conversations(request=request)
        conversations = list(response)
        print(f"Conversations found: {len(conversations)}")
        for conversation in conversations:
            print(f"Conversation ID: {conversation.name}")
            if conversation.start_time:
                print(f"Creation Date: {conversation.start_time}")
            print(f"Language Code: {conversation.language_code}")
            print(f"Source: {conversation.source.name}")
            print(f"Turn Count: {conversation.turn_count}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list conversations for project_id={project_id}, "
            f"location_id={location_id}, app_id={app_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_conversations_list]