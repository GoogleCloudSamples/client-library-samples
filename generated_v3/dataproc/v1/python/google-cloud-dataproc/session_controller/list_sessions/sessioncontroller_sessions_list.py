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

# [START dataproc_v1_sessioncontroller_sessions_list]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import dataproc_v1


def list_sessions(project_id: str, location_id: str) -> None:
    """Lists Dataproc sessions in a specified location.

    Args:
        project_id: The Google Cloud project ID hosting the Dataproc sessions.
        location_id: The Dataproc region where the sessions reside.
    """
    client = dataproc_v1.SessionControllerClient(
        client_options=ClientOptions(
            api_endpoint=f"{location_id}-dataproc.googleapis.com:443"
        )
    )
    parent = f"projects/{project_id}/locations/{location_id}"

    request = dataproc_v1.ListSessionsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_sessions(request=request)
        for session in page_result:
            print(f"Session name: {session.name}")
            print(f"Session state: {session.state}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list sessions in project={project_id}, location={location_id}: {error}",
            file=sys.stderr,
        )
        raise


# [END dataproc_v1_sessioncontroller_sessions_list]