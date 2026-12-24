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

# [START composer_v1_environments_userworkloadssecret_update]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1

client = service_v1.EnvironmentsClient()


def update_user_workloads_secret(
    project_id: str,
    location_id: str,
    environment_id: str,
    user_workloads_secret_id: str,
) -> None:
    """Updates a user workloads Secret in a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Cloud Composer
          environment resides (for example, 'us-central1').
        environment_id: The ID of the Cloud Composer environment. Must start
          with a lowercase letter followed by up to 63 lowercase letters,
          numbers, or hyphens, and cannot end with a hyphen.
        user_workloads_secret_id: The ID of the user workloads Secret to update.
    """
    secret_path = (
        f"projects/{project_id}/locations/{location_id}/environments/"
        f"{environment_id}/userWorkloadsSecrets/{user_workloads_secret_id}"
    )

    # Updates perform a full replacement of secret values in the data map.
    user_workloads_secret = service_v1.UserWorkloadsSecret(
        name=secret_path,
        data={"api_key": "ZXhhbXBsZV92YWx1ZQ=="},
    )

    try:
        response = client.update_user_workloads_secret(
            user_workloads_secret=user_workloads_secret
        )
        print(f"Updated user workloads secret: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to update user workloads secret "
            f"(project_id={project_id}, location_id={location_id}, "
            f"environment_id={environment_id}, "
            f"user_workloads_secret_id={user_workloads_secret_id}): {e}",
            file=sys.stderr,
        )
        raise


# [END composer_v1_environments_userworkloadssecret_update]