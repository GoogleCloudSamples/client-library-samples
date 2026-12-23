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

# [START ces_v1_sessionservice_run_session]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1


def run_session(
    project_id: str, location_id: str, app_id: str, session_id: str
) -> None:
    """Runs a session against a Customer Engagement Suite application.

    Args:
        project_id: The Google Cloud project ID where the CES app is deployed.
        location_id: The Google Cloud location ID.
        app_id: The ID of the existing CES application.
        session_id: A unique identifier for the conversation session.
    """
    client = ces_v1.SessionServiceClient()

    session_path = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/sessions/{session_id}"
    )
    config = ces_v1.SessionConfig(session=session_path)
    inputs = [ces_v1.SessionInput(text="Hello")]

    request = ces_v1.RunSessionRequest(
        config=config,
        inputs=inputs,
    )

    try:
        response = client.run_session(request=request)
        print(f"Session ID: {session_id}")
        print(f"Outputs Count: {len(response.outputs)}")
        for output in response.outputs:
            if output.text:
                print(f"Output Text: {output.text}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to run session {session_id} for app {app_id} "
            f"in project {project_id} location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_sessionservice_run_session]