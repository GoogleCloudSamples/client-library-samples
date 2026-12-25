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

# [START composer_v1_environments_userworkloadssecret_create]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1

client = service_v1.EnvironmentsClient()


def create_user_workloads_secret(
    project_id: str,
    location_id: str,
    environment_id: str,
    user_workloads_secret_id: str,
) -> None:
    """Creates a user workloads Secret in a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the Cloud Composer environment is located (for example, 'us-central1').
        environment_id: The ID of the Cloud Composer environment (for example, 'example-environment-id').
        user_workloads_secret_id: The ID of the user workloads Secret to create (for example, 'example-secret').
    """
    parent = (
        f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"
    )
    user_workloads_secret = service_v1.UserWorkloadsSecret(
        name=f"projects/{project_id}/locations/{location_id}/environments/{environment_id}/userWorkloadsSecrets/{user_workloads_secret_id}",
        data={"api_key": "ZXhhbXBsZV92YWx1ZQ=="},
    )

    try:
        response = client.create_user_workloads_secret(
            parent=parent,
            user_workloads_secret=user_workloads_secret,
        )
        print(f"Created user workloads Secret: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create user workloads Secret {user_workloads_secret_id} "
            f"in environment {environment_id} (project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END composer_v1_environments_userworkloadssecret_create]