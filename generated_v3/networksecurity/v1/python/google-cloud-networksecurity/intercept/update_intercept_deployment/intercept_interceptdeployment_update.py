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

# [START networksecurity_v1_intercept_interceptdeployment_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1
from google.protobuf import field_mask_pb2

def update_intercept_deployment(
    project_id: str, location_id: str, intercept_deployment_id: str
) -> None:
    """Update an intercept deployment's description.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (zone or region) for the intercept
          deployment, for example, us-central1-a.
        intercept_deployment_id: The ID of the intercept deployment to update.
    """
    client = network_security_v1.InterceptClient()
    deployment_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"interceptDeployments/{intercept_deployment_id}"
    )

    intercept_deployment = network_security_v1.InterceptDeployment(
        name=deployment_name,
        description="Updated description for intercept deployment",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_intercept_deployment(
            intercept_deployment=intercept_deployment,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated intercept deployment: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update intercept deployment {intercept_deployment_id} "
            f"in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_intercept_interceptdeployment_update]