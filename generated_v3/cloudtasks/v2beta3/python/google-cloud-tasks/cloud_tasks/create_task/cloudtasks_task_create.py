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

# [START cloudtasks_v2beta3_cloudtasks_task_create]
import sys

import google.api_core.exceptions
from google.cloud import tasks_v2beta3

client = tasks_v2beta3.CloudTasksClient()


def create_task(project_id: str, location_id: str, queue_id: str) -> None:
    """Use the create_task method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the queue is located (for example, 'us-central1').
        queue_id: The ID of the Cloud Tasks queue to which the task will be added.
    """
    parent = client.queue_path(project_id, location_id, queue_id)
    task = tasks_v2beta3.Task(
        http_request=tasks_v2beta3.HttpRequest(
            http_method=tasks_v2beta3.HttpMethod.POST,
            url="https://example.com/taskhandler",
            body=b"Payload data for task execution",
            headers={"Content-Type": "application/octet-stream"},
        )
    )

    try:
        response = client.create_task(parent=parent, task=task)
        print(f"Created task: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the queue exists and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateTask request failed for queue {queue_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END cloudtasks_v2beta3_cloudtasks_task_create]