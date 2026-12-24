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

# [START infra-manager_v1_config_deploymentgroup_get]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def get_deployment_group(
    project_id: str, location_id: str, deployment_group_id: str
) -> None:
    """Retrieves details of an existing deployment group.

    Args:
        project_id: The Google Cloud project ID (for example,
            'example-project-id').
        location_id: The Google Cloud region where the service is located (for
            example, 'us-central1').
        deployment_group_id: The caller-chosen ID of the deployment group to
            retrieve (for example, 'example-deployment-group').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"deploymentGroups/{deployment_group_id}"
    )

    try:
        response = client.get_deployment_group(name=name)
        print(f"Retrieved deployment group: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get deployment group {deployment_group_id} "
            f"in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END infra-manager_v1_config_deploymentgroup_get]