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

# [START composer_v1_environments_environment_get]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1


def get_environment(project_id: str, location_id: str, environment_id: str) -> None:
    """Retrieves an existing Cloud Composer environment.

    Args:
        project_id: The ID of the Google Cloud project containing the Cloud
          Composer environment.
        location_id: The Google Cloud region where the Cloud Composer
          environment is located (for example, 'us-central1').
        environment_id: The ID of the Cloud Composer environment.
    """
    client = service_v1.EnvironmentsClient()
    name = f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"
    request = service_v1.GetEnvironmentRequest(name=name)

    try:
        environment = client.get_environment(request=request)
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get environment '{environment_id}' in project '{project_id}' and location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise

    state_name = service_v1.Environment.State(environment.state).name
    print(f"Environment: {environment.name}")
    print(f"Create Time: {environment.create_time}")
    print(f"State: {state_name}")
    print(f"UUID: {environment.uuid}")
# [END composer_v1_environments_environment_get]