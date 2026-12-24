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

# [START discoveryengine_v1beta_conversationalsearchservice_conversations_list]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta


def list_conversations(project_id: str, location_id: str, data_store_id: str) -> None:
    """Lists conversations associated with a specific DataStore.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location where the DataStore is
          provisioned (for example, 'global' or 'us-central1').
        data_store_id: The unique identifier of the DataStore whose
          conversations are being listed.
    """
    client_options = (
        ClientOptions(api_endpoint=f"{location_id}-discoveryengine.googleapis.com")
        if location_id != "global"
        else None
    )
    client = discoveryengine_v1beta.ConversationalSearchServiceClient(
        client_options=client_options
    )

    parent = (
        f"projects/{project_id}/locations/{location_id}"
        f"/collections/default_collection/dataStores/{data_store_id}"
    )

    request = discoveryengine_v1beta.ListConversationsRequest(
        parent=parent,
    )

    try:
        pager = client.list_conversations(request=request)
        for conversation in pager:
            print(f"Conversation: {conversation.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list conversations for project_id={project_id} "
            f"location_id={location_id} data_store_id={data_store_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_conversationalsearchservice_conversations_list]