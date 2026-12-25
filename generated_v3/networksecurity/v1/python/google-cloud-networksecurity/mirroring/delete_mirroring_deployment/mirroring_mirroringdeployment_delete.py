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

# [START networksecurity_v1_mirroring_mirroringdeployment_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1

client = network_security_v1.MirroringClient()


def delete_mirroring_deployment(
    project_id: str, location_id: str, mirroring_deployment_id: str
) -> None:
    """Delete a mirroring deployment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (typically a zone such as 'us-central1-a') for the mirroring deployment.
        mirroring_deployment_id: The ID of the mirroring deployment to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/mirroringDeployments/{mirroring_deployment_id}"

    try:
        operation = client.delete_mirroring_deployment(name=name)
        print(f"Waiting for operation {operation.operation.name} to complete...")
        operation.result()
        print(f"Deleted mirroring deployment: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete mirroring deployment {mirroring_deployment_id} "
            f"in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_mirroring_mirroringdeployment_delete]