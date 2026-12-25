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

# [START composer_v1_environments_execute_airflow_command]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1

client = service_v1.EnvironmentsClient()


def execute_airflow_command(
    project_id: str,
    location_id: str,
    environment_id: str,
    command: str,
    subcommand: str,
    parameters: str,
) -> None:
    """Execute an Airflow CLI command in a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Cloud Composer
          environment is located.
        environment_id: The identifier of the Cloud Composer environment.
        command: The Airflow CLI command to execute (for example, 'dags',
          'version').
        subcommand: The Airflow CLI subcommand to execute (for example, 'list').
        parameters: Parameters and flags for the Airflow command.
    """
    environment_path = (
        f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"
    )

    if isinstance(parameters, str):
        parameter_list = [parameters] if parameters else []
    else:
        parameter_list = list(parameters)

    request = service_v1.ExecuteAirflowCommandRequest(
        environment=environment_path,
        command=command,
        subcommand=subcommand,
        parameters=parameter_list,
    )

    try:
        response = client.execute_airflow_command(request=request)
        print(f"Execution ID: {response.execution_id}")
        print(f"Pod: {response.pod}")
        print(f"Pod Namespace: {response.pod_namespace}")
        if response.error:
            print(f"Error: {response.error}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: failed to execute Airflow command '{command}' in environment '{environment_id}' (project '{project_id}', location '{location_id}'): {exc}",
            file=sys.stderr,
        )
        raise
# [END composer_v1_environments_execute_airflow_command]