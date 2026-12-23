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

# [START geminidataanalytics_v1_datachatservice_messages_list]
import sys

import google.api_core.exceptions
from google.cloud import geminidataanalytics_v1

client = geminidataanalytics_v1.DataChatServiceClient()


def list_messages(project_id: str, location_id: str, conversation_id: str) -> None:
    """Lists messages within a conversation.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or location where the conversation is hosted (for example, 'us-central1').
        conversation_id: The identifier of the conversation whose messages are being listed. Must be an existing conversation ID created previously or retrieved from ListConversations.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/conversations/{conversation_id}"
    )

    request = geminidataanalytics_v1.ListMessagesRequest(parent=parent)

    try:
        response = client.list_messages(request=request)
        message_count = 0
        for message in response:
            message_count += 1
            print(f"Message name: {message.name}")
        print(f"Listed {message_count} messages for conversation {conversation_id}.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list messages for project_id={project_id} location_id={location_id} conversation_id={conversation_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END geminidataanalytics_v1_datachatservice_messages_list]