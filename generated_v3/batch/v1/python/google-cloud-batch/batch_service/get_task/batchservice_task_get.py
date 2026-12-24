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

# [START batch_v1_batchservice_task_get]
import sys

from google.api_core import exceptions
from google.cloud import batch_v1


def get_task(
    project_id: str,
    location_id: str,
    job_id: str,
    task_group_id: str,
    task_id: str,
) -> None:
    """Retrieve details for a specific task in a Cloud Batch job.

    Args:
        project_id: The Google Cloud project ID containing the target Batch job
          and task.
        location_id: The Google Cloud region hosting the Batch job and task (for
          example, 'us-central1').
        job_id: The identifier of the existing Batch job.
        task_group_id: The identifier of the task group within the job (for
          example, 'group0').
        task_id: The identifier of the task (for example, '0').
    """
    client = batch_v1.BatchServiceClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/jobs/{job_id}"
        f"/taskGroups/{task_group_id}/tasks/{task_id}"
    )

    try:
        response = client.get_task(name=name)
    except exceptions.GoogleAPICallError as err:
        print(
            f"error: failed to retrieve task '{task_id}' in job '{job_id}' "
            f"(project={project_id}, location={location_id}, "
            f"task_group={task_group_id}): {err}",
            file=sys.stderr,
        )
        raise

    print(f"Task name: {response.name}")
    print(f"Task status: {response.status.state.name}")
# [END batch_v1_batchservice_task_get]