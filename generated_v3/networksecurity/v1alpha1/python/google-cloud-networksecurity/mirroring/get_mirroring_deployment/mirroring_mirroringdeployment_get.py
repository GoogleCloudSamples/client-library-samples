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

# [START networksecurity_v1alpha1_mirroring_mirroringdeployment_get]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1

client = network_security_v1alpha1.MirroringClient()


def get_mirroring_deployment(
    project_id: str, location_id: str, mirroring_deployment_id: str
) -> None:
    """Retrieves details of a specific mirroring deployment.

    Args:
        project_id: Google Cloud project ID hosting the mirroring deployment.
        location_id: Google Cloud location (zone) where the mirroring deployment is located (for example, 'us-central1-a').
        mirroring_deployment_id: ID of the mirroring deployment to retrieve (for example, 'example-deployment').
    """
    name = f"projects/{project_id}/locations/{location_id}/mirroringDeployments/{mirroring_deployment_id}"

    try:
        response = client.get_mirroring_deployment(name=name)
        print(f"Retrieved mirroring deployment: {response.name}")
        print(f"Mirroring deployment state: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: Failed to retrieve mirroring deployment {mirroring_deployment_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_mirroring_mirroringdeployment_get]