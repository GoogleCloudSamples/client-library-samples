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

# [START ces_v1beta_agentservice_deployment_update]
import sys

import google.api_core.exceptions
from google.cloud import ces_v1beta
from google.protobuf import field_mask_pb2

client = ces_v1beta.AgentServiceClient()


def update_deployment(
    project_id: str, location_id: str, app_id: str, deployment_id: str
) -> None:
    """Updates an existing deployment in Customer Engagement Suite.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID (for example, 'global' or a
          supported region).
        app_id: The ID of the parent App.
        deployment_id: The ID of the deployment to update.
    """
    deployment = ces_v1beta.Deployment(
        name=(
            f"projects/{project_id}/locations/{location_id}/apps/{app_id}/"
            f"deployments/{deployment_id}"
        ),
        display_name="Updated Deployment Display Name",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["display_name"])

    request = ces_v1beta.UpdateDeploymentRequest(
        deployment=deployment,
        update_mask=update_mask,
    )

    try:
        response = client.update_deployment(request=request)
        print(f"Updated deployment: {response.name}")
        print(f"Display Name: {response.display_name}")
        if response.create_time:
            print(f"Create Time: {response.create_time}")
        if response.update_time:
            print(f"Update Time: {response.update_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update deployment {deployment_id} in app "
            f"{app_id} (project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END ces_v1beta_agentservice_deployment_update]