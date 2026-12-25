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

# [START contactcenterinsights_v1_contactcenterinsights_conversation_get]
import sys

import google.api_core.exceptions
from google.cloud import contact_center_insights_v1

client = contact_center_insights_v1.ContactCenterInsightsClient()


def get_conversation(project_id: str, location_id: str, conversation_id: str) -> None:
    """Retrieve a conversation by ID.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        conversation_id: The ID of the conversation to retrieve.
    """
    name = f"projects/{project_id}/locations/{location_id}/conversations/{conversation_id}"

    try:
        request = contact_center_insights_v1.GetConversationRequest(name=name)
        response = client.get_conversation(request=request)
        print(f"Conversation ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Medium: {response.medium.name}")
        print(f"Turn Count: {response.turn_count}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve conversation {conversation_id} "
            f"in project={project_id} location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END contactcenterinsights_v1_contactcenterinsights_conversation_get]