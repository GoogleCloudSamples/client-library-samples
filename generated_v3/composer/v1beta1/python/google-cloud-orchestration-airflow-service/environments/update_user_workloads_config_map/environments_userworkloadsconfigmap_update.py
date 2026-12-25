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

# [START composer_v1beta1_environments_userworkloadsconfigmap_update]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1beta1

client = service_v1beta1.EnvironmentsClient()


def update_user_workloads_config_map(
    project_id: str,
    location_id: str,
    environment_id: str,
    user_workloads_config_map_id: str,
) -> None:
    """Update a user workloads ConfigMap in a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID hosting the Cloud Composer environment.
        location_id: The Google Cloud region where the Cloud Composer environment is located (for example, 'us-central1').
        environment_id: The ID of the Cloud Composer environment.
        user_workloads_config_map_id: The ID of the user workloads ConfigMap to update.
    """
    config_map_name = (
        f"projects/{project_id}/locations/{location_id}/environments/"
        f"{environment_id}/userWorkloadsConfigMaps/{user_workloads_config_map_id}"
    )

    try:
        # UpdateUserWorkloadsConfigMap performs a full replacement.
        # Retrieve the existing ConfigMap before modifying its contents.
        user_workloads_config_map = client.get_user_workloads_config_map(
            name=config_map_name
        )
        user_workloads_config_map.name = config_map_name
        user_workloads_config_map.data["config_key"] = "updated_value"

        response = client.update_user_workloads_config_map(
            user_workloads_config_map=user_workloads_config_map
        )
        print(f"Data: {dict(response.data)}")
        print(f"Updated user workloads ConfigMap: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to update user workloads ConfigMap "
            f"(project_id={project_id}, location_id={location_id}, "
            f"environment_id={environment_id}, "
            f"user_workloads_config_map_id={user_workloads_config_map_id}): {exc}",
            file=sys.stderr,
        )
        raise
# [END composer_v1beta1_environments_userworkloadsconfigmap_update]