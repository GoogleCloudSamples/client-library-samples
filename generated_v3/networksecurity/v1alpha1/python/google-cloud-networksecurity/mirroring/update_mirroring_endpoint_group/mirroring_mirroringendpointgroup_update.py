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

# [START networksecurity_v1alpha1_mirroring_mirroringendpointgroup_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1
from google.protobuf import field_mask_pb2


def update_mirroring_endpoint_group(
    project_id: str, location_id: str, mirroring_endpoint_group_id: str
) -> None:
    """Updates the description of an existing Mirroring Endpoint Group.

    Args:
        project_id: The Google Cloud project ID containing the mirroring endpoint group.
        location_id: The location ID of the mirroring endpoint group, typically 'global'.
        mirroring_endpoint_group_id: The identifier of the existing Mirroring Endpoint Group to update.
    """
    client = network_security_v1alpha1.MirroringClient()
    endpoint_group_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"mirroringEndpointGroups/{mirroring_endpoint_group_id}"
    )

    mirroring_endpoint_group = network_security_v1alpha1.MirroringEndpointGroup(
        name=endpoint_group_name,
        description="Updated description for mirroring endpoint group",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_mirroring_endpoint_group(
            mirroring_endpoint_group=mirroring_endpoint_group,
            update_mask=update_mask,
        )
        # Wait for the long-running operation to complete
        response = operation.result()
        print(f"Updated mirroring endpoint group: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update mirroring endpoint group "
            f"(project_id={project_id}, location_id={location_id}, "
            f"mirroring_endpoint_group_id={mirroring_endpoint_group_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_mirroring_mirroringendpointgroup_update]