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

# [START networksecurity_v1_intercept_interceptendpointgroupassociation_create]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1

client = network_security_v1.InterceptClient()


def create_intercept_endpoint_group_association(
    project_id: str,
    location_id: str,
    intercept_endpoint_group_association_id: str,
    intercept_endpoint_group_id: str,
    network_id: str,
) -> None:
    """Creates an intercept endpoint group association linking a VPC network to an intercept endpoint group.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location for the association (for example, 'global').
        intercept_endpoint_group_association_id: The caller-chosen ID for the new association, or an empty string for a server-generated ID.
        intercept_endpoint_group_id: The ID of the existing intercept endpoint group to link with the VPC network.
        network_id: The ID or name of the existing VPC network to associate with the intercept endpoint group.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    intercept_endpoint_group_association = (
        network_security_v1.InterceptEndpointGroupAssociation(
            intercept_endpoint_group=f"projects/{project_id}/locations/{location_id}/interceptEndpointGroups/{intercept_endpoint_group_id}",
            network=f"projects/{project_id}/global/networks/{network_id}",
        )
    )

    try:
        operation = client.create_intercept_endpoint_group_association(
            parent=parent,
            intercept_endpoint_group_association_id=intercept_endpoint_group_association_id,
            intercept_endpoint_group_association=intercept_endpoint_group_association,
        )
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Intercept Endpoint Group: {response.intercept_endpoint_group}")
        print(f"Network: {response.network}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create intercept endpoint group association "
            f"(project_id={project_id}, location_id={location_id}, "
            f"intercept_endpoint_group_id={intercept_endpoint_group_id}, "
            f"network_id={network_id}): {error}",
            file=sys.stderr,
        )
        raise


# [END networksecurity_v1_intercept_interceptendpointgroupassociation_create]