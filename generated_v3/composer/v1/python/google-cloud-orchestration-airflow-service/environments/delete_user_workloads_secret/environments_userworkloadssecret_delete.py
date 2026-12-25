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

# [START composer_v1_environments_userworkloadssecret_delete]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1

client = service_v1.EnvironmentsClient()


def delete_user_workloads_secret(
    project_id: str,
    location_id: str,
    environment_id: str,
    user_workloads_secret_id: str,
) -> None:
    """Delete a user workloads Secret in a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        location_id: The Google Cloud region where the service is located (for example, 'us-central1')
        environment_id: ID of the Environment (for example, 'example-environment-id')
        user_workloads_secret_id: ID of the UserWorkloadsSecret (for example, 'example-userworkloadssecret-id')
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/environments/"
        f"{environment_id}/userWorkloadsSecrets/{user_workloads_secret_id}"
    )

    request = service_v1.DeleteUserWorkloadsSecretRequest(name=name)

    try:
        client.delete_user_workloads_secret(request=request)
        print(f"Deleted user workloads secret: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete user workloads secret "
            f"(project_id={project_id}, location_id={location_id}, "
            f"environment_id={environment_id}, "
            f"user_workloads_secret_id={user_workloads_secret_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END composer_v1_environments_userworkloadssecret_delete]