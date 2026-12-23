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

# [START ces_v1beta_sessionservice_run_session]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import ces_v1beta


def run_session(
    project_id: str, location_id: str, app_id: str, session_id: str
) -> None:
    """Runs a conversation session using SessionService.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the CES app.
        app_id: The ID of the existing CES application.
        session_id: The caller-chosen unique identifier for the conversation session.
    """
    client_options = ClientOptions(
        api_endpoint=f"ces.{location_id}.rep.googleapis.com"
    )
    client = ces_v1beta.SessionServiceClient(client_options=client_options)

    config = ces_v1beta.SessionConfig(
        session=f"projects/{project_id}/locations/{location_id}/apps/{app_id}/sessions/{session_id}"
    )
    inputs = [ces_v1beta.SessionInput(text="Hello")]

    request = ces_v1beta.RunSessionRequest(
        config=config,
        inputs=inputs,
    )

    try:
        response = client.run_session(request=request)
        print(f"Run session response: {response}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to run session for project={project_id}, "
            f"location={location_id}, app={app_id}, session={session_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_sessionservice_run_session]