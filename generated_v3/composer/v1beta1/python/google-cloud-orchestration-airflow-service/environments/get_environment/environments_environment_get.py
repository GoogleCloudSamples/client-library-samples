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

# [START composer_v1beta1_environments_environment_get]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1beta1

client = service_v1beta1.EnvironmentsClient()


def get_environment(project_id: str, location_id: str, environment_id: str) -> None:
    """Retrieves an existing Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID where the Cloud Composer environment is located.
        location_id: The Google Cloud region where the Cloud Composer environment is located (for example, 'us-central1').
        environment_id: The caller-chosen identifier of the Cloud Composer environment.
    """
    name = f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"

    request = service_v1beta1.GetEnvironmentRequest(
        name=name,
    )

    try:
        response = client.get_environment(request=request)
        print(f"Environment name: {response.name}")
        print(f"State: {response.state.name}")
        print(f"Airflow URI: {response.config.airflow_uri}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get environment {environment_id} in {project_id}/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END composer_v1beta1_environments_environment_get]