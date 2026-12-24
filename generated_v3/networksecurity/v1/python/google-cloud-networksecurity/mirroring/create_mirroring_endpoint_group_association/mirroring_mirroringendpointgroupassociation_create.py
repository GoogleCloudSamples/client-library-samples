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

# [START networksecurity_v1_mirroring_mirroringendpointgroupassociation_create]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1

client = network_security_v1.MirroringClient()


def create_mirroring_endpoint_group_association(
    project_id: str,
    location_id: str,
    mirroring_endpoint_group_association_id: str,
    mirroring_endpoint_group_id: str,
    network_id: str,
) -> None:
    """Creates a mirroring endpoint group association.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the association is created (typically 'global').
        mirroring_endpoint_group_association_id: The caller-chosen identifier to use for the new mirroring endpoint group association.
        mirroring_endpoint_group_id: The resource ID of the existing Mirroring Endpoint Group to associate.
        network_id: The name or ID of the existing VPC network to associate (for example, 'default').
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    mirroring_endpoint_group_association = (
        network_security_v1.MirroringEndpointGroupAssociation(
            mirroring_endpoint_group=(
                f"projects/{project_id}/locations/{location_id}/"
                f"mirroringEndpointGroups/{mirroring_endpoint_group_id}"
            ),
            network=f"projects/{project_id}/global/networks/{network_id}",
        )
    )

    try:
        # CreateMirroringEndpointGroupAssociation is a long-running operation.
        operation = client.create_mirroring_endpoint_group_association(
            parent=parent,
            mirroring_endpoint_group_association_id=mirroring_endpoint_group_association_id,
            mirroring_endpoint_group_association=mirroring_endpoint_group_association,
        )
        response = operation.result()
        print(f"Created mirroring endpoint group association: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: Failed to create mirroring endpoint group association "
            f"(project_id={project_id}, location_id={location_id}, "
            f"mirroring_endpoint_group_association_id={mirroring_endpoint_group_association_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_mirroring_mirroringendpointgroupassociation_create]