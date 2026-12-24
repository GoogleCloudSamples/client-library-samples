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

# [START ces_v1beta_agentservice_appversion_delete]
import sys

from google.api_core.exceptions import GoogleAPICallError, NotFound
from google.cloud import ces_v1beta


def delete_app_version(
    project_id: str,
    location: str,
    app_id: str,
    version_id: str,
) -> None:
    """Deletes an app version."""
    client = ces_v1beta.AgentServiceClient()
    name = client.app_version_path(project_id, location, app_id, version_id)

    request = ces_v1beta.DeleteAppVersionRequest(
        name=name,
    )

    try:
        client.delete_app_version(request=request)
        print(f"Deleted app version: {name}")
    except (NotFound, GoogleAPICallError) as exc:
        print(
            f"error: failed to delete app version {version_id} in app {app_id} "
            f"(project_id={project_id}, location={location}): {exc}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_appversion_delete]