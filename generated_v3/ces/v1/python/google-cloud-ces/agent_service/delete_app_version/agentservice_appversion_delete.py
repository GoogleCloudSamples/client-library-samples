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

# [START ces_v1_agentservice_appversion_delete]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def delete_app_version(
    project_id: str, location_id: str, app_id: str, version_id: str
) -> None:
    """Deletes an app version from a CES app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'us' or 'eu').
        app_id: The ID of the CES app containing the app version. This is
          caller-specified or server-assigned at app creation.
        version_id: The ID of the app version to delete. Read this from an
          existing AppVersion resource or ListAppVersions response. Version
          aliases such as 'latest' are forbidden.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/apps/{app_id}/"
        f"versions/{version_id}"
    )

    request = ces_v1.DeleteAppVersionRequest(name=name)

    try:
        client.delete_app_version(request=request)
        print(f"Deleted app version: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete app version (project_id={project_id}, "
            f"location_id={location_id}, app_id={app_id}, "
            f"version_id={version_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_appversion_delete]