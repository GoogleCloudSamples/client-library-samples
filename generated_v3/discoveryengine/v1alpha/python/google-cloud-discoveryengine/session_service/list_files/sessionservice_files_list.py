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

# [START discoveryengine_v1alpha_sessionservice_files_list]
import sys

import google.api_core.exceptions
from google.cloud import discoveryengine_v1alpha

client = discoveryengine_v1alpha.SessionServiceClient()


def list_files(
    project_id: str,
    location_id: str,
    collection_id: str,
    engine_id: str,
    session_id: str,
) -> None:
    """Lists files associated with a session in Discovery Engine.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the service is located (for
          example, 'global').
        collection_id: ID of the Collection (for example, 'default_collection').
        engine_id: ID of the Engine hosting the session.
        session_id: ID of the Session whose files are being listed.
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/collections/"
        f"{collection_id}/engines/{engine_id}/sessions/{session_id}"
    )

    request = discoveryengine_v1alpha.ListFilesRequest(parent=parent)

    try:
        response = client.list_files(request=request)
        file_count = 0
        for session_file in response:
            file_count += 1
            print(f"Found file: {session_file.name}")
        print(f"Listed {file_count} file(s) in session {session_id}.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list session files for project_id={project_id} "
            f"location_id={location_id} collection_id={collection_id} "
            f"engine_id={engine_id} session_id={session_id}: {error.message}",
            file=sys.stderr,
        )
        raise


# [END discoveryengine_v1alpha_sessionservice_files_list]