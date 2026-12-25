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

# [START networksecurity_v1alpha1_mirroring_mirroringdeploymentgroup_create]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1


def create_mirroring_deployment_group(
    project_id: str,
    location_id: str,
    mirroring_deployment_group_id: str,
    network_id: str,
) -> None:
    """Creates a mirroring deployment group.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location for the deployment group (for example, 'global').
        mirroring_deployment_group_id: Caller-chosen ID for the new MirroringDeploymentGroup (for example, 'example-deployment-group').
        network_id: The ID of the existing VPC network to use for all child deployments (for example, 'default').
    """
    client = network_security_v1alpha1.MirroringClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    mirroring_deployment_group = (
        network_security_v1alpha1.MirroringDeploymentGroup(
            network=f"projects/{project_id}/global/networks/{network_id}"
        )
    )

    try:
        operation = client.create_mirroring_deployment_group(
            parent=parent,
            mirroring_deployment_group_id=mirroring_deployment_group_id,
            mirroring_deployment_group=mirroring_deployment_group,
        )
        response = operation.result()
        print(f"Created mirroring deployment group: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create mirroring deployment group '{mirroring_deployment_group_id}' "
            f"in project '{project_id}' location '{location_id}': {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_mirroring_mirroringdeploymentgroup_create]