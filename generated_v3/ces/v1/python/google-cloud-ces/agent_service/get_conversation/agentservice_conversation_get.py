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

# [START ces_v1_agentservice_conversation_get]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def get_conversation(
    project_id: str, location_id: str, app_id: str, conversation_id: str
) -> None:
    """Retrieves a conversation resource from a CES app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or region ID.
        app_id: The ID of the CES app.
        conversation_id: The server-generated ID of the conversation.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/"
        f"conversations/{conversation_id}"
    )

    request = ces_v1.GetConversationRequest(
        name=name,
    )

    try:
        response = client.get_conversation(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.start_time}")
        print(f"Source: {response.source.name}")
        print(f"Turn Count: {response.turn_count}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get conversation {conversation_id} in app "
            f"{app_id} (project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise


# [END ces_v1_agentservice_conversation_get]