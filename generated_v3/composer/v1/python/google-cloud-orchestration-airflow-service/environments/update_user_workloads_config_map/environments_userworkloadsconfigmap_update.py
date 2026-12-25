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

# [START composer_v1_environments_userworkloadsconfigmap_update]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1

client = service_v1.EnvironmentsClient()


def update_user_workloads_config_map(
    project_id: str,
    location_id: str,
    environment_id: str,
    user_workloads_config_map_id: str,
) -> None:
    """Updates a user workloads ConfigMap in a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID where the Cloud Composer
          environment is hosted.
        location_id: The Google Cloud region hosting the Cloud Composer
          environment.
        environment_id: The ID of the existing Cloud Composer environment.
        user_workloads_config_map_id: The ID of the user workloads ConfigMap to
          update.
    """
    config_map_name = (
        f"projects/{project_id}/locations/{location_id}/environments/"
        f"{environment_id}/userWorkloadsConfigMaps/{user_workloads_config_map_id}"
    )

    try:
        # Retrieve the existing ConfigMap to preserve configuration entries
        user_workloads_config_map = client.get_user_workloads_config_map(
            name=config_map_name
        )
        user_workloads_config_map.data["example_key"] = "example_value"

        response = client.update_user_workloads_config_map(
            user_workloads_config_map=user_workloads_config_map
        )
        print(f"Updated ConfigMap: {response.name}")
        print(f"Data: {dict(response.data)}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to update user workloads ConfigMap {user_workloads_config_map_id} "
            f"in environment {environment_id} (project={project_id}, location={location_id}): {err}",
            file=sys.stderr,
        )
        raise
# [END composer_v1_environments_userworkloadsconfigmap_update]