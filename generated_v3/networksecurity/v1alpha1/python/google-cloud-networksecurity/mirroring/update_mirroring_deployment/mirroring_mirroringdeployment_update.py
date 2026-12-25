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

# [START networksecurity_v1alpha1_mirroring_mirroringdeployment_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1
from google.protobuf import field_mask_pb2

client = network_security_v1alpha1.MirroringClient()


def update_mirroring_deployment(
    project_id: str, location_id: str, mirroring_deployment_id: str
) -> None:
    """Updates an existing mirroring deployment's description.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The deployment location or zone (for example, 'us-central1-a').
        mirroring_deployment_id: The identifier of the Mirroring Deployment to update.
    """
    mirroring_deployment = network_security_v1alpha1.MirroringDeployment(
        name=f"projects/{project_id}/locations/{location_id}/mirroringDeployments/{mirroring_deployment_id}",
        description="Updated description for the mirroring deployment",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_mirroring_deployment(
            mirroring_deployment=mirroring_deployment,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated mirroring deployment: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Description: {response.description}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: Failed to update mirroring deployment '{mirroring_deployment_id}' "
            f"in project '{project_id}', location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_mirroring_mirroringdeployment_update]