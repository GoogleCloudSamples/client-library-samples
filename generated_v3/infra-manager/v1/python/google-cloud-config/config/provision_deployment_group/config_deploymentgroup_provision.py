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

# [START infra_manager_v1_config_provision_deployment_group]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def provision_deployment_group(
    project_id: str, location_id: str, deployment_group_id: str
) -> None:
    """Provisions an Infrastructure Manager deployment group.

    Args:
        project_id: Google Cloud project ID (for example, 'example-project-id').
        location_id: Google Cloud region where the service is located (for example, 'us-central1').
        deployment_group_id: ID of the deployment group (for example, 'example-deploymentgroup-id').
    """
    name = f"projects/{project_id}/locations/{location_id}/deploymentGroups/{deployment_group_id}"

    request = config_v1.ProvisionDeploymentGroupRequest(
        name=name,
    )

    try:
        operation = client.provision_deployment_group(request=request)
        response = operation.result()
        print(f"Provisioned deployment group: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to provision deployment group project_id={project_id} location_id={location_id} deployment_group_id={deployment_group_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_provision_deployment_group]