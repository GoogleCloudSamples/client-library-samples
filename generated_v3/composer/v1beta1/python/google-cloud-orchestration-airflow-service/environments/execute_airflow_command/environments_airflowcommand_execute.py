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

# [START composer_v1beta1_environments_execute_airflow_command]
import sys
from typing import Sequence, Union

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1beta1

client = service_v1beta1.EnvironmentsClient()


def execute_airflow_command(
    project_id: str,
    location_id: str,
    environment_id: str,
    command: str,
    subcommand: str,
    parameters: Union[Sequence[str], str],
) -> None:
    """Executes an Airflow CLI command in a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID hosting the Cloud Composer environment.
        location_id: The Google Cloud region where the Cloud Composer environment resides (for example, 'us-central1').
        environment_id: The ID of the Cloud Composer environment. Must start with a lowercase letter followed by up to 63 lowercase letters, numbers, or hyphens, and cannot end with a hyphen.
        command: The Airflow CLI command to execute (for example, 'dags', 'tasks', or 'version').
        subcommand: The Airflow CLI subcommand to execute (for example, 'list'). Optional for commands that do not require a subcommand.
        parameters: Arguments and flags for the Airflow command/subcommand as an array of strings (for example, ['--output=json']).
    """
    environment_path = (
        f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"
    )

    if isinstance(parameters, str):
        command_parameters = parameters.split() if parameters else []
    else:
        command_parameters = list(parameters)

    request = service_v1beta1.ExecuteAirflowCommandRequest(
        environment=environment_path,
        command=command,
        subcommand=subcommand,
        parameters=command_parameters,
    )

    try:
        response = client.execute_airflow_command(request=request)
        print(f"Airflow command execution ID: {response.execution_id}")
        print(f"Pod: {response.pod}")
        print(f"Pod namespace: {response.pod_namespace}")
        if response.error:
            print(f"Error: {response.error}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: execute_airflow_command failed for project_id={project_id} "
            f"location_id={location_id} environment_id={environment_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END composer_v1beta1_environments_execute_airflow_command]