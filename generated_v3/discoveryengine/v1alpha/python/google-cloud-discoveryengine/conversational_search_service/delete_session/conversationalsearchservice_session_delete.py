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

# [START discoveryengine_v1alpha_conversationalsearchservice_session_delete]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.ConversationalSearchServiceClient()


def delete_session(
    project_id: str, location_id: str, data_store_id: str, session_id: str
) -> None:
    """Delete a Discovery Engine session.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'global')
        data_store_id: ID of the DataStore (for example, 'example-datastore-id')
        session_id: ID of the Session (for example, 'example-session-id')
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/dataStores/{data_store_id}/sessions/{session_id}"
    )

    try:
        client.delete_session(name=name)
        print(f"Deleted session: {name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to delete session {session_id} in data store {data_store_id} "
            f"(project={project_id}, location={location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_conversationalsearchservice_session_delete]