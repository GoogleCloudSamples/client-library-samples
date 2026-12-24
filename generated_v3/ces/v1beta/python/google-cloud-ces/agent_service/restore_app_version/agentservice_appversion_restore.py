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

# [START ces_v1beta_agentservice_restore_app_version]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def restore_app_version(project_id: str, location_id: str, app_id: str, version_id: str) -> None:
    """Restore a CES app version to overwrite the current draft app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location ID (for example, 'us' or 'eu').
        app_id: The ID of the CES app.
        version_id: The ID of the app version to restore.
    """
    name = f"projects/{project_id}/locations/{location_id}/apps/{app_id}/versions/{version_id}"

    request = ces_v1beta.RestoreAppVersionRequest(
        name=name,
    )

    try:
        operation = client.restore_app_version(request=request)
        print("Waiting for the restore operation to complete...")
        operation.result()
        print(f"Restored app version: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to restore app version {version_id} for app {app_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_restore_app_version]