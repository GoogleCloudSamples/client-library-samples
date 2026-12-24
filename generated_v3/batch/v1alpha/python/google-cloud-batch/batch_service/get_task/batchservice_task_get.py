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

# [START batch_v1alpha_batchservice_task_get]
import sys

import google.api_core.exceptions
from google.cloud import batch_v1alpha


def get_task(
    project_id: str,
    location_id: str,
    job_id: str,
    task_group_id: str,
    task_id: str,
) -> None:
    """Retrieves details of a specific Batch task.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the Batch job and task are
          located.
        job_id: The ID of the Batch job containing the task group.
        task_group_id: The ID of the task group within the Batch job.
        task_id: The ID or index of the Task.
    """
    client = batch_v1alpha.BatchServiceClient()

    name = f"projects/{project_id}/locations/{location_id}/jobs/{job_id}/taskGroups/{task_group_id}/tasks/{task_id}"

    try:
        response = client.get_task(name=name)
        print(f"Retrieved task: {response.name}")
        print(f"Task status: {response.status.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to get task {task_id} in project {project_id}, "
            f"location {location_id}, job {job_id}, task group {task_group_id}: {exc}",
            file=sys.stderr,
        )
        raise


# [END batch_v1alpha_batchservice_task_get]