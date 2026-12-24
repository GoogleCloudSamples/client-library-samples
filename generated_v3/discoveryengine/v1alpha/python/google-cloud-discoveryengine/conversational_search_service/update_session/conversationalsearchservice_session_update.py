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

# [START discoveryengine_v1alpha_conversationalsearchservice_session_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha
from google.protobuf import field_mask_pb2

client = discoveryengine_v1alpha.ConversationalSearchServiceClient()


def update_session(
    project_id: str, location_id: str, data_store_id: str, session_id: str
) -> None:
    """Updates a session in Google Cloud Discovery Engine.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location/region ID, such as 'global'.
        data_store_id: The ID of the DataStore containing the session.
        session_id: The ID of the Session to update.
    """
    session = discoveryengine_v1alpha.Session(
        name=(
            f"projects/{project_id}/locations/{location_id}"
            f"/dataStores/{data_store_id}/sessions/{session_id}"
        ),
        display_name="example-updated-session-display-name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_session(
            session=session,
            update_mask=update_mask,
        )
        print(f"Updated session: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update session {session_id} in project "
            f"{project_id}, location {location_id}, data store {data_store_id}: "
            f"{error}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_conversationalsearchservice_session_update]