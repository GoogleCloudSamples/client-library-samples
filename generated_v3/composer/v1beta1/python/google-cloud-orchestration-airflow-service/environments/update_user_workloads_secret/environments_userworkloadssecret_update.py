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

# [START composer_v1beta1_environments_userworkloadssecret_update]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1beta1

client = service_v1beta1.EnvironmentsClient()


def update_user_workloads_secret(
    project_id: str,
    location_id: str,
    environment_id: str,
    user_workloads_secret_id: str,
) -> None:
    """Updates an existing user workloads Secret in a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region hosting the Cloud Composer environment.
        environment_id: The identifier of the Cloud Composer environment.
        user_workloads_secret_id: The identifier of the user workloads secret to update.
    """
    secret_name = (
        f"projects/{project_id}/locations/{location_id}/environments/"
        f"{environment_id}/userWorkloadsSecrets/{user_workloads_secret_id}"
    )

    # Secret data values must be base64-encoded strings.
    user_workloads_secret = service_v1beta1.UserWorkloadsSecret(
        name=secret_name,
        data={"example_key": "ZXhhbXBsZV92YWx1ZQ=="},
    )

    try:
        response = client.update_user_workloads_secret(
            user_workloads_secret=user_workloads_secret
        )
        print(f"Updated user workloads Secret: {response.name}")
        print(f"Data keys: {sorted(response.data.keys())}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update user workloads secret "
            f"(project_id={project_id}, location_id={location_id}, "
            f"environment_id={environment_id}, "
            f"user_workloads_secret_id={user_workloads_secret_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END composer_v1beta1_environments_userworkloadssecret_update]