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

# [START discoveryengine_v1beta_conversationalsearchservice_session_delete]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.ConversationalSearchServiceClient()


def delete_session(
    project_id: str, location_id: str, data_store_id: str, session_id: str
) -> None:
    """Deletes a session from a Discovery Engine data store.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location where the data store is hosted (for example,
          'global').
        data_store_id: The ID of the DataStore containing the session.
        session_id: The ID of the Session to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/dataStores/"
        f"{data_store_id}/sessions/{session_id}"
    )

    request = discoveryengine_v1beta.DeleteSessionRequest(name=name)

    try:
        client.delete_session(request=request)
        print(f"Deleted session: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete session {session_id} in data store "
            f"{data_store_id} (project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1beta_conversationalsearchservice_session_delete]