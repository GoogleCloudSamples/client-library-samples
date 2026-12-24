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

# [START networksecurity_v1_intercept_interceptendpointgroup_create]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1

client = network_security_v1.InterceptClient()


def create_intercept_endpoint_group(
    project_id: str,
    location_id: str,
    intercept_endpoint_group_id: str,
    intercept_deployment_group_id: str,
) -> None:
    """Creates a Network Security Intercept Endpoint Group.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location (for example, 'global').
        intercept_endpoint_group_id: An identifier for the new InterceptEndpointGroup (for example, 'example-endpoint-group').
        intercept_deployment_group_id: The ID of the existing InterceptDeploymentGroup to associate (for example, 'example-deployment-group').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    deployment_group_path = (
        f"projects/{project_id}/locations/{location_id}/"
        f"interceptDeploymentGroups/{intercept_deployment_group_id}"
    )
    intercept_endpoint_group = network_security_v1.InterceptEndpointGroup(
        intercept_deployment_group=deployment_group_path
    )

    try:
        operation = client.create_intercept_endpoint_group(
            parent=parent,
            intercept_endpoint_group_id=intercept_endpoint_group_id,
            intercept_endpoint_group=intercept_endpoint_group,
        )
        response = operation.result()
        print(f"Created Intercept Endpoint Group: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Intercept Deployment Group: {response.intercept_deployment_group}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as exception:
        print(
            f"error: failed to create InterceptEndpointGroup "
            f"(project_id={project_id}, location={location_id}, "
            f"intercept_endpoint_group_id={intercept_endpoint_group_id}, "
            f"intercept_deployment_group_id={intercept_deployment_group_id}): {exception}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_intercept_interceptendpointgroup_create]