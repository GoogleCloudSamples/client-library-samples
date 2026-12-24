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

# [START composer_v1_environments_userworkloadsconfigmap_get]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1

client = service_v1.EnvironmentsClient()


def get_user_workloads_config_map(
    project_id: str,
    location_id: str,
    environment_id: str,
    user_workloads_config_map_id: str,
) -> None:
    """Retrieve a user workloads ConfigMap from a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID (for example,
          'example-project-id').
        location_id: The Google Cloud region where the Cloud Composer
          environment resides (for example, 'us-central1').
        environment_id: The ID of the Cloud Composer environment (for example,
          'example-environment'). Must start with a lowercase letter followed by
          up to 63 lowercase letters, numbers, or hyphens, and cannot end with a
          hyphen.
        user_workloads_config_map_id: The ID of the user workloads ConfigMap to
          retrieve (for example, 'example-configmap').
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"environments/{environment_id}/"
        f"userWorkloadsConfigMaps/{user_workloads_config_map_id}"
    )

    request = service_v1.GetUserWorkloadsConfigMapRequest(name=name)

    try:
        response = client.get_user_workloads_config_map(request=request)
        print(f"Retrieved user workloads ConfigMap: {response.name}")
        print(f"ConfigMap data entries: {len(response.data)}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get user workloads ConfigMap "
            f"{user_workloads_config_map_id} in environment {environment_id} "
            f"(project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END composer_v1_environments_userworkloadsconfigmap_get]