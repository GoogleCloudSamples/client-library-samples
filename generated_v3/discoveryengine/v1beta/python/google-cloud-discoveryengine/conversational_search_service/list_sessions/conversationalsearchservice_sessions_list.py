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

# [START discoveryengine_v1beta_conversationalsearchservice_sessions_list]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.ConversationalSearchServiceClient()


def list_sessions(project_id: str, location_id: str, data_store_id: str) -> None:
    """Lists sessions for a data store.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global').
        data_store_id: The caller-provided ID of the existing DataStore to list sessions from.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/dataStores/{data_store_id}"
    )

    request = discoveryengine_v1beta.ListSessionsRequest(
        parent=parent,
    )

    try:
        response = client.list_sessions(request=request)
        for session in response:
            print(f"Session name: {session.name}")
            print(f"  State: {session.state.name}")
            print(f"  User pseudo ID: {session.user_pseudo_id}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: list_sessions failed for project_id={project_id}, "
            f"location_id={location_id}, data_store_id={data_store_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_conversationalsearchservice_sessions_list]