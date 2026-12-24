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

# [START ces_v1beta_agentservice_app_create]
import sys

from google.api_core.client_options import ClientOptions
import google.api_core.exceptions
from google.cloud import ces_v1beta


def create_app(project_id: str, location_id: str, app_id: str) -> None:
    """Creates an app using the AgentService client.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location or region ID for the app (for example, 'us'
            or 'eu').
        app_id: The unique identifier for the app. If empty, the server
            automatically assigns a unique ID.
    """
    client_options = ClientOptions(
        api_endpoint=f"ces.{location_id}.rep.googleapis.com"
    )
    client = ces_v1beta.AgentServiceClient(client_options=client_options)

    parent = f"projects/{project_id}/locations/{location_id}"
    app = ces_v1beta.App(display_name="Customer Service Agent App")

    try:
        operation = client.create_app(
            parent=parent,
            app_id=app_id,
            app=app,
        )
        response = operation.result()
        print(f"Created app: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create app {app_id!r} in project {project_id!r} "
            f"location {location_id!r}: {exc}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_app_create]