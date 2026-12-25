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

# [START composer_v1beta1_environments_userworkloadssecret_get]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1beta1

client = service_v1beta1.EnvironmentsClient()


def get_user_workloads_secret(
    project_id: str,
    location_id: str,
    environment_id: str,
    user_workloads_secret_id: str,
) -> None:
    """Gets an existing user workloads secret in a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        environment_id: The caller-chosen identifier of the Cloud Composer environment (for example, 'example-environment')
        user_workloads_secret_id: The caller-chosen identifier of the UserWorkloadsSecret (for example, 'example-secret')
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"environments/{environment_id}/userWorkloadsSecrets/{user_workloads_secret_id}"
    )

    request = service_v1beta1.GetUserWorkloadsSecretRequest(
        name=name,
    )

    try:
        response = client.get_user_workloads_secret(request=request)
        print(f"Retrieved user workloads secret: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get user workloads secret {user_workloads_secret_id} "
            f"in environment {environment_id} (project_id={project_id}, location_id={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END composer_v1beta1_environments_userworkloadssecret_get]