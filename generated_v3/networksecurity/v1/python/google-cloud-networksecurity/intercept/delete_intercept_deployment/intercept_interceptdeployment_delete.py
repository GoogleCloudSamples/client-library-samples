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

# [START networksecurity_v1_intercept_interceptdeployment_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1

client = network_security_v1.InterceptClient()


def delete_intercept_deployment(
    project_id: str, location_id: str, intercept_deployment_id: str
) -> None:
    """Deletes an InterceptDeployment resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location or zone of the intercept deployment (for example, 'us-central1-a').
        intercept_deployment_id: The identifier of the InterceptDeployment to delete.
    """
    name = f"projects/{project_id}/locations/{location_id}/interceptDeployments/{intercept_deployment_id}"

    try:
        operation = client.delete_intercept_deployment(name=name)
        print(f"Waiting for operation to complete: {operation.operation.name}")
        operation.result()
        print(f"Deleted InterceptDeployment: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete InterceptDeployment {intercept_deployment_id} "
            f"in project={project_id} location={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_intercept_interceptdeployment_delete]