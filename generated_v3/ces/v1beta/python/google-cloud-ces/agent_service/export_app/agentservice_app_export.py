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

# [START ces_v1beta_agentservice_export_app]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta

client = ces_v1beta.AgentServiceClient()


def export_app(project_id: str, location_id: str, app_id: str) -> None:
    """Exports an app from Customer Engagement Suite.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region/location ID.
        app_id: The identifier of the app to export.
    """
    export_format = ces_v1beta.ExportAppRequest.ExportFormat.JSON
    name = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"

    request = ces_v1beta.ExportAppRequest(
        name=name,
        export_format=export_format,
    )

    try:
        operation = client.export_app(request=request)
        response = operation.result()
        print(f"App ID: {app_id}")
        if response.app_uri:
            print(f"App URI: {response.app_uri}")
        else:
            print(f"App Content Size: {len(response.app_content)} bytes")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to export app {app_id} in project {project_id} location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_export_app]