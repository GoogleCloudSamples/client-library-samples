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

# [START dataplex_v1_dataplexservice_task_delete]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataplexServiceClient()


def delete_task(location_id: str, lake_id: str, task_id: str, project_id: str) -> None:
    """Deletes a Dataplex task.

    Args:
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        lake_id: The ID of the parent Dataplex lake containing the task.
        task_id: The caller-assigned identifier of the Dataplex task to delete.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/lakes/{lake_id}/tasks/{task_id}"

    request = dataplex_v1.DeleteTaskRequest(name=name)

    try:
        operation = client.delete_task(request=request)
        print(f"Waiting for operation {operation.operation.name} to complete...")
        operation.result()
        print(f"Deleted task: {name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to delete task {task_id} in lake {lake_id} "
            f"(project={project_id}, location={location_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_dataplexservice_task_delete]