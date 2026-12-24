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

# [START cloudtasks_v2beta2_cloudtasks_test_iam_permissions]
import sys

import google.api_core.exceptions
from google.cloud import tasks_v2beta2

client = tasks_v2beta2.CloudTasksClient()


def test_iam_permissions(project_id: str, location_id: str, queue_id: str) -> None:
    """Tests IAM permissions on a Cloud Tasks queue.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region where the queue is located.
        queue_id: The ID of the queue to test permissions on.
    """
    resource = client.queue_path(project_id, location_id, queue_id)
    permissions = ["cloudtasks.queues.get", "cloudtasks.queues.getIamPolicy"]

    try:
        response = client.test_iam_permissions(
            resource=resource,
            permissions=permissions,
        )
        print(f"Allowed permissions: {response.permissions}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the queue ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: TestIamPermissions request failed for queue {queue_id} in location {location_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END cloudtasks_v2beta2_cloudtasks_test_iam_permissions]