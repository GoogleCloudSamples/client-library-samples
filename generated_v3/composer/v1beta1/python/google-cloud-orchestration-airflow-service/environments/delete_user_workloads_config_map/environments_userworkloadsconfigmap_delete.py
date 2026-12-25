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

# [START composer_v1beta1_environments_userworkloadsconfigmap_delete]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1beta1

client = service_v1beta1.EnvironmentsClient()


def delete_user_workloads_config_map(
    project_id: str,
    location_id: str,
    environment_id: str,
    user_workloads_config_map_id: str,
) -> None:
    """Deletes a user workloads ConfigMap from a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        environment_id: ID of the Environment (for example, 'example-environment-id')
        user_workloads_config_map_id: ID of the UserWorkloadsConfigMap (for example, 'example-userworkloadsconfigmap-id')
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/environments/"
        f"{environment_id}/userWorkloadsConfigMaps/{user_workloads_config_map_id}"
    )

    try:
        request = service_v1beta1.DeleteUserWorkloadsConfigMapRequest(
            name=name,
        )
        client.delete_user_workloads_config_map(request=request)
        print(f"Deleted user workloads ConfigMap: {name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to delete user workloads ConfigMap {user_workloads_config_map_id} "
            f"in environment {environment_id} (project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END composer_v1beta1_environments_userworkloadsconfigmap_delete]