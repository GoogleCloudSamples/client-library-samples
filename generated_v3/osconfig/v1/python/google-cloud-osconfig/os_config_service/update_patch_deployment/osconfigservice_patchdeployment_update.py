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

# [START osconfig_v1_osconfigservice_patchdeployment_update]
import sys

import google.api_core.exceptions
from google.cloud import osconfig_v1
from google.protobuf import field_mask_pb2

client = osconfig_v1.OsConfigServiceClient()


def update_patch_deployment(project_id: str, patch_deployment_id: str) -> None:
    """Updates an existing OS Config patch deployment.

    Args:
        project_id: The Google Cloud project ID.
        patch_deployment_id: The OS Config patch deployment ID.
    """
    deployment_name = (
        f"projects/{project_id}/patchDeployments/{patch_deployment_id}"
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        # Retrieve the existing deployment to preserve required fields like
        # instance_filter and schedule during request validation.
        patch_deployment = client.get_patch_deployment(name=deployment_name)
        patch_deployment.description = "Updated patch deployment"

        request = osconfig_v1.UpdatePatchDeploymentRequest(
            patch_deployment=patch_deployment,
            update_mask=update_mask,
        )

        response = client.update_patch_deployment(request=request)
        print(f"Updated patch deployment: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdatePatchDeployment failed for patch deployment"
            f" {patch_deployment_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END osconfig_v1_osconfigservice_patchdeployment_update]