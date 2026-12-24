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

# [START devicestreaming_v1_directaccessservice_devicesession_create]
import sys

import google.api_core.exceptions
from google.cloud import devicestreaming_v1


def create_device_session(project_id: str, device_session_id: str) -> None:
    """Creates a device session for Direct Access.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        device_session_id: Optional ID to use for the DeviceSession, which becomes
            the final component of the resource name. Valid characters are
            /[a-z][0-9]-/ and length must be 4-63 characters.
    """
    client = devicestreaming_v1.DirectAccessServiceClient()

    parent = f"projects/{project_id}"
    device_session = devicestreaming_v1.DeviceSession(
        android_device=devicestreaming_v1.AndroidDevice(
            android_model_id="shiba",
            android_version_id="34",
        )
    )

    try:
        response = client.create_device_session(
            parent=parent,
            device_session=device_session,
            device_session_id=device_session_id,
        )
        print(f"Session created: {response.name}")
        print(f"Session state: {response.state.name}")
    except (
        google.api_core.exceptions.AlreadyExists,
        google.api_core.exceptions.InvalidArgument,
        google.api_core.exceptions.PermissionDenied,
    ) as e:
        print(
            f"error: failed to create device session '{device_session_id}' in project '{project_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END devicestreaming_v1_directaccessservice_devicesession_create]