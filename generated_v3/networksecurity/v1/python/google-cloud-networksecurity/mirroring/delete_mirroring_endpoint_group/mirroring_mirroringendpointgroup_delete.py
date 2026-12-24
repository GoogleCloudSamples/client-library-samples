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

# [START networksecurity_v1_mirroring_mirroringendpointgroup_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1


def delete_mirroring_endpoint_group(
    project_id: str, location_id: str, mirroring_endpoint_group_id: str
) -> None:
    """Deletes a network security mirroring endpoint group.

    Args:
        project_id: The Google Cloud project ID hosting the mirroring endpoint
          group.
        location_id: The location of the mirroring endpoint group, typically
          'global'.
        mirroring_endpoint_group_id: The identifier of the mirroring endpoint
          group to delete.
    """
    client = network_security_v1.MirroringClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"mirroringEndpointGroups/{mirroring_endpoint_group_id}"
    )

    try:
        operation = client.delete_mirroring_endpoint_group(name=name)
        operation.result()
        print(f"Deleted mirroring endpoint group: {name}")
    except google.api_core.exceptions.NotFound as error:
        print(
            f"error: mirroring endpoint group not found (project_id={project_id}, "
            f"location_id={location_id}, mirroring_endpoint_group_id={mirroring_endpoint_group_id}): {error}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.FailedPrecondition as error:
        print(
            f"error: mirroring endpoint group has active associations (project_id={project_id}, "
            f"location_id={location_id}, mirroring_endpoint_group_id={mirroring_endpoint_group_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_mirroring_mirroringendpointgroup_delete]