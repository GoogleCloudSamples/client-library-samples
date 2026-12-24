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

# [START apihub_v1_apihub_deployment_update]
import sys

import google.api_core.exceptions
from google.cloud import apihub_v1
from google.protobuf import field_mask_pb2

client = apihub_v1.ApiHubClient(transport="rest")


def update_deployment(project_id: str, location_id: str, deployment_id: str) -> None:
    """Updates a deployment in API Hub.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location ID where the deployment is located
          (for example, 'us-central1' or 'global').
        deployment_id: The ID of the deployment to update (for example,
          'example-deployment-id'). This is caller-specified or system-generated
          at creation and can be retrieved from an existing deployment.
    """
    update_mask = field_mask_pb2.FieldMask(paths=["description"])
    deployment = apihub_v1.Deployment(
        name=f"projects/{project_id}/locations/{location_id}/deployments/{deployment_id}",
        description="Updated description for the API deployment",
    )

    try:
        response = client.update_deployment(
            deployment=deployment,
            update_mask=update_mask,
        )
        print(f"Create Time: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"Display Name: {response.display_name}")
        print(f"Resource ID: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update deployment {deployment_id} in "
            f"projects/{project_id}/locations/{location_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END apihub_v1_apihub_deployment_update]