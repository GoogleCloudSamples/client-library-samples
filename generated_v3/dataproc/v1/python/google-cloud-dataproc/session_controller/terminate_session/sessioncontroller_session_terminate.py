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

# [START dataproc_v1_sessioncontroller_terminate_session]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import dataproc_v1


def terminate_session(project_id: str, location_id: str, session_id: str) -> None:
    """Terminates an active Dataproc interactive session.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Dataproc region where the session is located.
        session_id: The ID of the session to terminate.
    """
    client_options = ClientOptions(
        api_endpoint=f"{location_id}-dataproc.googleapis.com:443"
    )
    client = dataproc_v1.SessionControllerClient(client_options=client_options)
    name = f"projects/{project_id}/locations/{location_id}/sessions/{session_id}"

    request = dataproc_v1.TerminateSessionRequest(
        name=name,
    )

    try:
        operation = client.terminate_session(request=request)
        response = operation.result()
        print(f"Session terminated: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to terminate session {session_id} in project {project_id}, location {location_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_sessioncontroller_terminate_session]