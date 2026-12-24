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

# [START devicestreaming_v1_directaccessservice_adb_connect]
import sys

import google.api_core.exceptions
from google.cloud import devicestreaming_v1


def adb_connect(project_id: str, device_session_id: str) -> None:
    """Establishes an ADB connection to an active device session.

    Args:
        project_id: The Google Cloud project ID containing the active device
          session.
        device_session_id: The identifier of the active DeviceSession to connect
          to via ADB.
    """
    client = devicestreaming_v1.DirectAccessServiceClient()

    session_name = f"projects/{project_id}/deviceSessions/{device_session_id}"
    metadata = [("x-omnilab-session-name", session_name)]

    try:
        requests = iter([
            devicestreaming_v1.AdbMessage(
                open=devicestreaming_v1.Open(
                    stream_id=1, service="shell:echo ok"
                )
            )
        ])
        responses = client.adb_connect(
            requests=requests, metadata=metadata
        )
        for response in responses:
            print(f"Device session ID: {device_session_id}")
            print(f"Received ADB message: {response}")
            break
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: adb_connect failed for project_id={project_id} "
            f"device_session_id={device_session_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END devicestreaming_v1_directaccessservice_adb_connect]