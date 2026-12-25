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

# [START discoveryengine_v1_conversationalsearchservice_session_create]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1

client = discoveryengine_v1.ConversationalSearchServiceClient()


def create_session(project_id: str, location_id: str, data_store_id: str) -> None:
    """Creates a conversational session for a data store.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'global').
        data_store_id: The unique identifier of the existing DataStore.
    """
    parent = f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"
    session = discoveryengine_v1.Session(
        user_pseudo_id="example-user-pseudo-id",
    )

    try:
        response = client.create_session(
            parent=parent,
            session=session,
        )
        print(f"Session created: {response.name}")
        print(f"Session state: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: create_session failed for project_id={project_id} location_id={location_id} data_store_id={data_store_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1_conversationalsearchservice_session_create]