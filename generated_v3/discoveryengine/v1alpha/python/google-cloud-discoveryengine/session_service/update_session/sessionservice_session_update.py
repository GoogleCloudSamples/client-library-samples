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

# [START discoveryengine_v1alpha_sessionservice_session_update]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha
from google.protobuf import field_mask_pb2

client = discoveryengine_v1alpha.SessionServiceClient()


def update_session(
    project_id: str, location_id: str, data_store_id: str, session_id: str
) -> None:
    """Updates an existing session in a Discovery Engine data store.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The geographic location of the data store (for example, 'global').
        data_store_id: The unique identifier of the DataStore.
        session_id: The server-generated ID of the session to update.
    """
    session_name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/dataStores/{data_store_id}/sessions/{session_id}"
    )

    session = discoveryengine_v1alpha.Session(
        name=session_name,
        display_name="Updated Session Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    try:
        response = client.update_session(
            session=session,
            update_mask=update_mask,
        )
        print(f"Updated session: {response.name}")
        print(f"Display name: {response.display_name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update session {session_id} in data store "
            f"{data_store_id} (project={project_id}, location={location_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END discoveryengine_v1alpha_sessionservice_session_update]