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

# [START ces_v1beta_agentservice_conversation_delete]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def delete_conversation(
    project_id: str, location_id: str, app_id: str, conversation_id: str
) -> None:
    """Deletes a conversation in a Customer Engagement Suite app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID.
        app_id: The ID of the CES app.
        conversation_id: The server-generated ID of the conversation to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/"
        f"conversations/{conversation_id}"
    )

    request = ces_v1beta.DeleteConversationRequest(
        name=name,
    )

    try:
        client.delete_conversation(request=request)
        print(f"Deleted conversation: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete conversation {conversation_id} "
            f"in app {app_id} (project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_conversation_delete]