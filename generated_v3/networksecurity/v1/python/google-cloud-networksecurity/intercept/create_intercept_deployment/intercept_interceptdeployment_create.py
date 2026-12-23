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

# [START networksecurity_v1_intercept_interceptdeployment_create]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1


def create_intercept_deployment(
    project_id: str,
    location_id: str,
    intercept_deployment_id: str,
    intercept_deployment_group_id: str,
    forwarding_rule_id: str,
) -> None:
    """Creates an InterceptDeployment resource.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud zone where the deployment is created (for example, 'us-central1-a').
        intercept_deployment_id: The unique identifier for the InterceptDeployment (for example, 'example-deployment').
        intercept_deployment_group_id: The ID of an existing global InterceptDeploymentGroup (for example, 'example-deployment-group').
        forwarding_rule_id: The ID of an existing Compute Engine regional forwarding rule (for example, 'example-forwarding-rule').
    """
    client = network_security_v1.InterceptClient()

    region = location_id.rsplit("-", 1)[0]
    parent = f"projects/{project_id}/locations/{location_id}"
    intercept_deployment = network_security_v1.InterceptDeployment(
        forwarding_rule=(
            f"projects/{project_id}/regions/{region}/forwardingRules/{forwarding_rule_id}"
        ),
        intercept_deployment_group=(
            f"projects/{project_id}/locations/global/interceptDeploymentGroups/{intercept_deployment_group_id}"
        ),
    )

    try:
        operation = client.create_intercept_deployment(
            parent=parent,
            intercept_deployment_id=intercept_deployment_id,
            intercept_deployment=intercept_deployment,
        )
        response = operation.result()
        print(f"Created intercept deployment: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to create intercept deployment {intercept_deployment_id} in {project_id}/{location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_intercept_interceptdeployment_create]