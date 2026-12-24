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

# [START networksecurity_v1alpha1_intercept_interceptendpointgroup_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1
from google.protobuf import field_mask_pb2

client = network_security_v1alpha1.InterceptClient()


def update_intercept_endpoint_group(
    project_id: str, location_id: str, intercept_endpoint_group_id: str
) -> None:
    """Updates an Intercept Endpoint Group description.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The cloud location (for example, 'global').
        intercept_endpoint_group_id: The identifier of the Intercept Endpoint Group to update.
    """
    resource_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"interceptEndpointGroups/{intercept_endpoint_group_id}"
    )

    intercept_endpoint_group = network_security_v1alpha1.InterceptEndpointGroup(
        name=resource_name,
        description="Updated description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_intercept_endpoint_group(
            intercept_endpoint_group=intercept_endpoint_group,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated Intercept Endpoint Group: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update Intercept Endpoint Group "
            f"(project_id={project_id}, location_id={location_id}, "
            f"intercept_endpoint_group_id={intercept_endpoint_group_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_intercept_interceptendpointgroup_update]