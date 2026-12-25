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

# [START infra_manager_v1_config_statefile_delete]
import sys

import google.api_core.exceptions
from google.cloud import config_v1

client = config_v1.ConfigClient()


def delete_statefile(project_id: str, location_id: str, deployment_id: str, lock_id: str) -> None:
    """Deletes the state file of a locked deployment in Infrastructure Manager.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        deployment_id: ID of the Deployment (for example, 'example-deployment-id').
        lock_id: The numeric lock ID generated when the deployment was locked (for example, '1234567890').
    """
    name = f"projects/{project_id}/locations/{location_id}/deployments/{deployment_id}"

    request = config_v1.DeleteStatefileRequest(
        name=name,
        lock_id=int(lock_id),
    )

    try:
        client.delete_statefile(request=request)
        print(f"Deleted state file for deployment: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete state file for project_id={project_id}, "
            f"location_id={location_id}, deployment_id={deployment_id}, lock_id={lock_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END infra_manager_v1_config_statefile_delete]