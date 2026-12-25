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

# [START networksecurity_v1_mirroring_mirroringdeploymentgroup_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1


def delete_mirroring_deployment_group(
    project_id: str, location_id: str, mirroring_deployment_group_id: str
) -> None:
    """Deletes a mirroring deployment group.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (for example, 'global').
        mirroring_deployment_group_id: The identifier of the deployment group to delete.
    """
    client = network_security_v1.MirroringClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"mirroringDeploymentGroups/{mirroring_deployment_group_id}"
    )

    try:
        operation = client.delete_mirroring_deployment_group(name=name)
        print(f"Waiting for deletion operation to complete: {operation.operation.name}")
        operation.result()
        print(f"Deleted mirroring deployment group: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete mirroring deployment group '{mirroring_deployment_group_id}' "
            f"in project '{project_id}', location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_mirroring_mirroringdeploymentgroup_delete]