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

# [START composer_v1_environments_environment_create]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1

client = service_v1.EnvironmentsClient()


def create_environment(
    project_id: str,
    location_id: str,
    environment_id: str,
    service_account: str,
) -> None:
    """Create a Cloud Composer environment.

    Args:
        project_id: The ID of the Google Cloud project in which to create the Cloud Composer environment.
        location_id: The Google Cloud region where the Cloud Composer environment is created (for example, 'us-central1').
        environment_id: The identifier of the Cloud Composer environment to create. Must start with a lowercase letter followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
        service_account: The email address of the Google Cloud service account used by the environment's node VMs.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    environment = service_v1.Environment(
        name=f"projects/{project_id}/locations/{location_id}/environments/{environment_id}",
        config=service_v1.EnvironmentConfig(
            environment_size=service_v1.EnvironmentConfig.EnvironmentSize.ENVIRONMENT_SIZE_SMALL,
            node_config=service_v1.NodeConfig(
                service_account=service_account,
            ),
        ),
    )

    try:
        # CreateEnvironment is a long-running operation.
        operation = client.create_environment(
            parent=parent,
            environment=environment,
        )
        response = operation.result(timeout=2400)
        print(f"Created environment: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"State: {response.state.name}")
        print(f"UUID: {response.uuid}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to create environment {environment_id} in projects/{project_id}/locations/{location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END composer_v1_environments_environment_create]