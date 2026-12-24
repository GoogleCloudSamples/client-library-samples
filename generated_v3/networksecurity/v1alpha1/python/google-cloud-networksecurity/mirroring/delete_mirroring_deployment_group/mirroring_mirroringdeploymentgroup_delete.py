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

# [START networksecurity_v1alpha1_mirroring_mirroringdeploymentgroup_delete]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1

client = network_security_v1alpha1.MirroringClient()


def delete_mirroring_deployment_group(
    project_id: str, location_id: str, mirroring_deployment_group_id: str
) -> None:
    """Deletes a mirroring deployment group.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location for the mirroring deployment group (typically
          'global').
        mirroring_deployment_group_id: The ID of the mirroring deployment group
          to delete.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"mirroringDeploymentGroups/{mirroring_deployment_group_id}"
    )

    try:
        operation = client.delete_mirroring_deployment_group(name=name)
        operation.result()
        print(f"Deleted mirroring deployment group: {name}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to delete mirroring deployment group "
            f"project_id={project_id} location_id={location_id} "
            f"mirroring_deployment_group_id={mirroring_deployment_group_id}: {err}",
            file=sys.stderr,
        )
        raise


# [END networksecurity_v1alpha1_mirroring_mirroringdeploymentgroup_delete]