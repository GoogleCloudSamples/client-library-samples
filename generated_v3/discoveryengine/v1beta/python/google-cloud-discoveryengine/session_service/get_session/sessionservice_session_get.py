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

# [START discoveryengine_v1beta_sessionservice_session_get]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1beta

client = discoveryengine_v1beta.SessionServiceClient()


def get_session(
    project_id: str, location_id: str, data_store_id: str, session_id: str
) -> None:
    """Retrieves a session from the Discovery Engine data store.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the data store and session
          reside (typically 'global').
        data_store_id: The ID of the DataStore containing the session.
        session_id: The ID of the Session to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"collections/default_collection/dataStores/{data_store_id}/"
        f"sessions/{session_id}"
    )

    request = discoveryengine_v1beta.GetSessionRequest(
        name=name,
    )

    try:
        response = client.get_session(request=request)
        print(f"Retrieved session: {response.name}")
        print(f"Session state: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to retrieve session (project_id={project_id}, "
            f"location_id={location_id}, data_store_id={data_store_id}, "
            f"session_id={session_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1beta_sessionservice_session_get]