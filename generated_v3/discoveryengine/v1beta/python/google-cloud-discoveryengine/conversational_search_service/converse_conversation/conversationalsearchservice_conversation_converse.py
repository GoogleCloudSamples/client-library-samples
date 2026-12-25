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

# [START discoveryengine_v1beta_conversationalsearchservice_converse_conversation]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.ConversationalSearchServiceClient()


def converse_conversation(
    project_id: str, location_id: str, data_store_id: str, conversation_id: str
) -> None:
    """Use the converse_conversation method.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the service is located (for example, 'global').
        data_store_id: ID of the DataStore (for example, 'example-datastore-id').
        conversation_id: The ID of the Conversation, or '-' to activate auto session mode.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/dataStores/"
        f"{data_store_id}/conversations/{conversation_id}"
    )
    query = discoveryengine_v1beta.TextInput(input="What is Vertex AI Search?")

    request = discoveryengine_v1beta.ConverseConversationRequest(
        name=name,
        query=query,
    )

    try:
        response = client.converse_conversation(request=request)
        print(f"Conversation: {response.conversation.name}")
        print(f"Reply: {response.reply.reply}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to converse in conversation for project '{project_id}', "
            f"location '{location_id}', data_store '{data_store_id}', "
            f"conversation '{conversation_id}': {error}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1beta_conversationalsearchservice_converse_conversation]