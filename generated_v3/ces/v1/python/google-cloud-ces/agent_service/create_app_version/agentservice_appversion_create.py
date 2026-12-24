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

# [START ces_v1_agentservice_appversion_create]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def create_app_version(
    project_id: str, location_id: str, app_id: str, app_version_id: str
) -> None:
    """Creates an immutable snapshot version of an app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us' or 'eu').
        app_id: The ID of the parent app.
        app_version_id: The identifier for the app version, or an empty string for auto-generation.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"
    app_version = ces_v1.AppVersion(
        display_name="Initial Release",
        description="Example app version snapshot",
    )

    request = ces_v1.CreateAppVersionRequest(
        parent=parent,
        app_version=app_version,
        app_version_id=app_version_id,
    )

    try:
        response = client.create_app_version(request=request)
        print(f"Created app version: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create app version "
            f"(project_id={project_id}, location_id={location_id}, "
            f"app_id={app_id}, app_version_id={app_version_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_appversion_create]