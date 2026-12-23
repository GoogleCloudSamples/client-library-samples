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

# [START composer_v1_environments_userworkloadsconfigmaps_list]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1

client = service_v1.EnvironmentsClient()


def list_user_workloads_config_maps(
    project_id: str, location_id: str, environment_id: str
) -> None:
    """Lists user workloads ConfigMaps in a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Composer environment is located (for example, 'us-central1').
        environment_id: The ID of the existing Cloud Composer environment.
    """
    parent = f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"

    try:
        request = service_v1.ListUserWorkloadsConfigMapsRequest(parent=parent)
        page_result = client.list_user_workloads_config_maps(request=request)

        for config_map in page_result:
            print(f"ConfigMap name: {config_map.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list user workloads ConfigMaps for project={project_id}, location={location_id}, environment={environment_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END composer_v1_environments_userworkloadsconfigmaps_list]