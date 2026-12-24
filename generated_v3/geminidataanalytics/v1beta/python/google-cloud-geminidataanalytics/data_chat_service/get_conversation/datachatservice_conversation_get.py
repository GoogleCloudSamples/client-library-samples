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

# [START geminidataanalytics_v1beta_datachatservice_conversation_get]
import sys

import google.api_core.exceptions
from google.cloud import geminidataanalytics_v1beta

client = geminidataanalytics_v1beta.DataChatServiceClient()


def get_conversation(project_id: str, location_id: str, conversation_id: str) -> None:
    """Retrieves an existing conversation.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region (for example, 'global').
        conversation_id: The ID of the conversation to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/conversations/{conversation_id}"

    request = geminidataanalytics_v1beta.GetConversationRequest(
        name=name,
    )

    try:
        response = client.get_conversation(request=request)
        print(f"Conversation name: {response.name}")
        print(f"Title: {response.title}")
        print(f"Create time: {response.create_time}")
        print(f"Agents: {', '.join(response.agents)}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get conversation {conversation_id} in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END geminidataanalytics_v1beta_datachatservice_conversation_get]