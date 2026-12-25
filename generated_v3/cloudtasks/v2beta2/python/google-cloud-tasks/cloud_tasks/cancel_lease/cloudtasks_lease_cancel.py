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

# [START cloudtasks_v2beta2_cloudtasks_lease_cancel]
import sys

from google.api_core import exceptions
from google.cloud import tasks_v2beta2


def cancel_lease(
    project_id: str, location_id: str, queue_id: str, task_id: str
) -> None:
    """Cancels the lease of a pull task in Cloud Tasks.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud region where the queue is located (for example, 'us-central1').
        queue_id: The ID of the pull queue containing the task (for example, 'example-queue-id').
        task_id: The ID of the leased task (for example, 'example-task-id').
    """
    client = tasks_v2beta2.CloudTasksClient()
    name = f"projects/{project_id}/locations/{location_id}/queues/{queue_id}/tasks/{task_id}"

    try:
        task = client.get_task(request=tasks_v2beta2.GetTaskRequest(name=name))
        request = tasks_v2beta2.CancelLeaseRequest(
            name=name,
            schedule_time=task.schedule_time,
        )
        response = client.cancel_lease(request=request)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Schedule Time: {response.schedule_time}")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to cancel lease for task {task_id} in queue {queue_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END cloudtasks_v2beta2_cloudtasks_lease_cancel]