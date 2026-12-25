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

# [START cloudtasks_v2beta2_cloudtasks_renew_lease]
import sys

import google.api_core.exceptions
from google.cloud import tasks_v2beta2
from google.protobuf import duration_pb2

client = tasks_v2beta2.CloudTasksClient()


def renew_lease(
    project_id: str, location_id: str, queue_id: str, task_id: str
) -> None:
    """Use the renew_lease method to extend the lease duration of a pull task.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the queue is located (for example, 'us-central1').
        queue_id: The ID of the pull queue.
        task_id: The ID of the task whose lease is being renewed.
    """
    name = f"projects/{project_id}/locations/{location_id}/queues/{queue_id}/tasks/{task_id}"

    try:
        # Obtain the current schedule_time of the leased task required for renewal
        task = client.get_task(name=name)
        schedule_time = task.schedule_time
        lease_duration = duration_pb2.Duration(seconds=600)

        response = client.renew_lease(
            name=name,
            schedule_time=schedule_time,
            lease_duration=lease_duration,
        )
        print(f"Renewed lease for task: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        print(
            f"Error: Check that the task is currently leased and schedule_time matches: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: RenewLease request failed for task {task_id} in queue {queue_id}, "
            f"location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
# [END cloudtasks_v2beta2_cloudtasks_renew_lease]