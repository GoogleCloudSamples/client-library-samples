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

# [START networksecurity_v1_intercept_interceptendpointgroup_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1
from google.protobuf import field_mask_pb2

client = network_security_v1.InterceptClient()


def update_intercept_endpoint_group(
    project_id: str, location_id: str, intercept_endpoint_group_id: str
) -> None:
    """Update an existing intercept endpoint group.

    Args:
        project_id: The ID of the Google Cloud project.
        location_id: The Cloud location for the intercept endpoint group (typically 'global').
        intercept_endpoint_group_id: The ID of the intercept endpoint group to update.
    """
    endpoint_group_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"interceptEndpointGroups/{intercept_endpoint_group_id}"
    )

    intercept_endpoint_group = network_security_v1.InterceptEndpointGroup(
        name=endpoint_group_name,
        description="Updated intercept endpoint group description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_intercept_endpoint_group(
            intercept_endpoint_group=intercept_endpoint_group,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated intercept endpoint group: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update intercept endpoint group {intercept_endpoint_group_id} "
            f"in project {project_id} location {location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_intercept_interceptendpointgroup_update]