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

# [START ces_v1beta_agentservice_appversions_list]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def list_app_versions(project_id: str, location_id: str, app_id: str) -> None:
    """Lists all app versions for a CES app.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID.
        app_id: The identifier of the app whose versions are listed.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    request = ces_v1beta.ListAppVersionsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_app_versions(request=request)
        for app_version in page_result:
            print(f"Name: {app_version.name}")
            if app_version.display_name:
                print(f"Display Name: {app_version.display_name}")
            if app_version.create_time:
                print(f"Create Time: {app_version.create_time}")
            if app_version.creator:
                print(f"Creator: {app_version.creator}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list app versions for project_id={project_id} "
            f"location_id={location_id} app_id={app_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_appversions_list]