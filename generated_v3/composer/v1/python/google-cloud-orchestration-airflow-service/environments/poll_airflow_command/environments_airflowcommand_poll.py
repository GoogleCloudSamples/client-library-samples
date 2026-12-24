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

# [START composer_v1_environments_poll_airflow_command]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1

client = service_v1.EnvironmentsClient()


def poll_airflow_command(
    project_id: str,
    location_id: str,
    environment_id: str,
    execution_id: str,
    pod: str,
    pod_namespace: str,
    next_line_number: str,
) -> None:
    """Poll an Airflow CLI command execution in a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID where the Cloud Composer environment is located.
        location_id: The Cloud Composer region where the environment resides (for example, 'us-central1').
        environment_id: The identifier of the Cloud Composer environment.
        execution_id: The unique ID of the Airflow command execution returned by ExecuteAirflowCommand.
        pod: The name of the pod where the command is executed, returned by ExecuteAirflowCommand.
        pod_namespace: The namespace of the pod where the command is executed, returned by ExecuteAirflowCommand.
        next_line_number: Line number from which new logs should be fetched.
    """
    environment = (
        f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"
    )

    request = service_v1.PollAirflowCommandRequest(
        environment=environment,
        execution_id=execution_id,
        pod=pod,
        pod_namespace=pod_namespace,
        next_line_number=int(next_line_number),
    )

    try:
        response = client.poll_airflow_command(request=request)
        for line in response.output:
            print(f"[{line.line_number}] {line.content}")
        print(f"Output end: {response.output_end}")
        if response.exit_info.exit_code:
            print(f"Exit code: {response.exit_info.exit_code}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: poll_airflow_command failed for project_id={project_id} "
            f"location_id={location_id} environment_id={environment_id} "
            f"execution_id={execution_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END composer_v1_environments_poll_airflow_command]