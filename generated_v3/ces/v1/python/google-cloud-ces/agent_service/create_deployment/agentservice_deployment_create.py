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

# [START ces_v1_agentservice_deployment_create]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1

client = ces_v1.AgentServiceClient()


def create_deployment(
    project_id: str, location_id: str, app_id: str, deployment_id: str
) -> None:
    """Create a deployment for a CES app with a web UI channel profile.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the CES service is located (for example, 'us-central1').
        app_id: ID of the parent App (for example, 'example-app-id').
        deployment_id: The client-specified ID to use for the deployment, which becomes the final component of the deployment's resource name. If omitted, a unique ID is automatically assigned.
    """
    parent = f"projects/{project_id}/locations/{location_id}/apps/{app_id}"
    deployment = ces_v1.Deployment(
        display_name="Production Web Deployment",
        channel_profile=ces_v1.ChannelProfile(
            profile_id="web-profile",
            channel_type=ces_v1.ChannelProfile.ChannelType.WEB_UI,
        ),
    )

    try:
        response = client.create_deployment(
            parent=parent,
            deployment=deployment,
            deployment_id=deployment_id or None,
        )
        print(f"Created deployment: {response.name}")
        print(f"Display Name: {response.display_name}")
        print(f"Create Time: {response.create_time}")
        print(f"Channel Type: {response.channel_profile.channel_type.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create deployment {deployment_id} in {parent}: {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1_agentservice_deployment_create]