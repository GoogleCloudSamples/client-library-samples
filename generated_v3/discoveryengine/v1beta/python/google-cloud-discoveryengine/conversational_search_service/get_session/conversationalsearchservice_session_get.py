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

# [START discoveryengine_v1beta_conversationalsearchservice_session_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.ConversationalSearchServiceClient()


def get_session(project_id: str, location_id: str, data_store_id: str, session_id: str) -> None:
    """Retrieves an existing session from a Discovery Engine data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the data store is located (for example, 'global').
        data_store_id: The ID of the parent DataStore (for example, 'default_data_store').
        session_id: The ID of the Session to retrieve (for example, 'example-session-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/collections/default_collection/dataStores/{data_store_id}/sessions/{session_id}"

    try:
        response = client.get_session(name=name)
        print(f"Session name: {response.name}")
        print(f"Session state: {response.state}")
        print(f"User pseudo ID: {response.user_pseudo_id}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get session (project_id={project_id}, location_id={location_id}, data_store_id={data_store_id}, session_id={session_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_conversationalsearchservice_session_get]