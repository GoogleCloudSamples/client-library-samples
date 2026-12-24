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

# [START composer_v1_environments_stop_airflow_command]
import sys

import google.api_core.exceptions
from google.cloud.orchestration.airflow import service_v1


def stop_airflow_command(
    project_id: str,
    location_id: str,
    environment_id: str,
    execution_id: str,
    pod: str,
    pod_namespace: str,
    force: str,
) -> None:
    """Stops an actively executing Airflow CLI command in a Cloud Composer environment.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the Cloud Composer environment (for example, 'us-central1').
        environment_id: The ID of the Cloud Composer environment.
        execution_id: The unique ID of the Airflow command execution.
        pod: The name of the pod where the Airflow command executes.
        pod_namespace: The namespace of the pod where the Airflow command executes.
        force: If 'true', terminates execution forcefully (SIGKILL). If 'false', stops execution gracefully.
    """
    environment = (
        f"projects/{project_id}/locations/{location_id}/environments/{environment_id}"
    )
    is_force = str(force).lower() in ("true", "1")

    client = service_v1.EnvironmentsClient()
    request = service_v1.StopAirflowCommandRequest(
        environment=environment,
        execution_id=execution_id,
        pod=pod,
        pod_namespace=pod_namespace,
        force=is_force,
    )

    try:
        response = client.stop_airflow_command(request=request)
        print(f"Is Done: {response.is_done}")
        for line in response.output:
            print(line)
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to stop Airflow command execution_id={execution_id} "
            f"in project_id={project_id} location_id={location_id} "
            f"environment_id={environment_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END composer_v1_environments_stop_airflow_command]