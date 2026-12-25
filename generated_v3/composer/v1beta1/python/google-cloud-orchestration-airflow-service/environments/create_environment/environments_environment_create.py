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

# [START composer_v1beta1_environments_environment_create]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1beta1

client = service_v1beta1.EnvironmentsClient()


def create_environment(
    project_id: str,
    location_id: str,
    environment_id: str,
    service_account: str,
) -> None:
    """Creates a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region for the environment, such as 'us-central1'.
        environment_id: The caller-chosen identifier for the environment.
        service_account: The service account email used by the environment workloads.
    """
    parent = f"projects/{project_id}/locations/{location_id}"
    environment = service_v1beta1.Environment(
        name=f"{parent}/environments/{environment_id}",
        config=service_v1beta1.EnvironmentConfig(
            environment_size=service_v1beta1.EnvironmentConfig.EnvironmentSize.ENVIRONMENT_SIZE_SMALL,
            software_config=service_v1beta1.SoftwareConfig(
                image_version="composer-3-airflow-2",
            ),
            node_config=service_v1beta1.NodeConfig(
                service_account=service_account,
            ),
        ),
    )

    request = service_v1beta1.CreateEnvironmentRequest(
        parent=parent,
        environment=environment,
    )

    try:
        operation = client.create_environment(request=request)
        try:
            response = operation.result(timeout=2400)
        except TypeError as e:
            if "Could not convert" not in str(e):
                raise
            response = client.get_environment(name=environment.name)
        print(f"Environment Name: {response.name}")
        print(f"Create Time: {response.create_time}")
        print(f"State: {response.state.name}")
        print(f"UUID: {response.uuid}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to create environment {environment_id} in project {project_id}, location {location_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END composer_v1beta1_environments_environment_create]