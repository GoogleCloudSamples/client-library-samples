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

# [START discoveryengine_v1_conversationalsearchservice_conversation_delete]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1


def delete_conversation(
    project_id: str,
    location_id: str,
    data_store_id: str,
    conversation_id: str,
) -> None:
    """Deletes a conversation from a data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region or location (for example, 'global').
        data_store_id: The ID of the data store (for example, 'example-datastore-id').
        conversation_id: The ID of the conversation to delete (for example, 'example-conversation-id').
    """
    client_options = (
        {"api_endpoint": f"{location_id}-discoveryengine.googleapis.com"}
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1.ConversationalSearchServiceClient(
        client_options=client_options
    )

    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/dataStores/{data_store_id}/conversations/{conversation_id}"
    )

    request = discoveryengine_v1.DeleteConversationRequest(
        name=name,
    )

    try:
        client.delete_conversation(request=request)
        print(f"Deleted conversation: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete conversation {conversation_id} "
            f"(project_id={project_id}, location_id={location_id}, "
            f"data_store_id={data_store_id}): {e}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1_conversationalsearchservice_conversation_delete]