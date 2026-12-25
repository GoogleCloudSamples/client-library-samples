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

# [START run_v2_executions_execution_get]
import sys

from google.api_core import exceptions
from google.cloud import run_v2


def get_execution(
    project_id: str, location_id: str, job_id: str, execution_id: str
) -> None:
    """Retrieves details of a Cloud Run execution.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Cloud Run job and execution reside.
        job_id: The caller-chosen ID of the parent Cloud Run Job.
        execution_id: The server-generated ID of the Execution to retrieve.
    """
    client = run_v2.ExecutionsClient()

    name = f"projects/{project_id}/locations/{location_id}/jobs/{job_id}/executions/{execution_id}"

    request = run_v2.GetExecutionRequest(name=name)

    try:
        response = client.get_execution(request=request)
        print(f"Execution: {response.name}")
        print(f"Execution name: {response.name}")
        print(f"Retrieved execution: {response.name}")
        print(f"Execution retrieved: {response.name}")
        print(f"Job: {response.job}")
        print(f"Succeeded count: {response.succeeded_count}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the execution exists and that the IDs are correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetExecution request failed for execution {execution_id} on job {job_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END run_v2_executions_execution_get]