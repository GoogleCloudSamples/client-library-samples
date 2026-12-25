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

# [START networksecurity_v1alpha1_intercept_interceptdeployment_get]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1

client = network_security_v1alpha1.InterceptClient()


def get_intercept_deployment(
    project_id: str, location_id: str, intercept_deployment_id: str
) -> None:
    """Retrieves an intercept deployment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud zone where the deployment is located (for example, 'us-central1-a').
        intercept_deployment_id: The caller-chosen ID of the InterceptDeployment to retrieve (for example, 'example-deployment-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/interceptDeployments/{intercept_deployment_id}"

    request = network_security_v1alpha1.GetInterceptDeploymentRequest(
        name=name,
    )

    try:
        response = client.get_intercept_deployment(request=request)
        print(f"Retrieved deployment: {response.name}")
        print(f"Deployment state: {response.state}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to retrieve intercept deployment {intercept_deployment_id} in {project_id}/{location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_intercept_interceptdeployment_get]