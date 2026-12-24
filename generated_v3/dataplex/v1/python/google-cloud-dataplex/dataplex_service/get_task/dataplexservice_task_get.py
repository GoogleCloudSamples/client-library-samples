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

# [START dataplex_v1_dataplexservice_task_get]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataplexServiceClient()


def get_task(location_id: str, lake_id: str, task_id: str, project_id: str) -> None:
    """Retrieve a Dataplex task resource.

    Args:
        location_id: The Google Cloud region where the service is located (for example, 'us-central1').
        lake_id: ID of the Lake (for example, 'example-lake-id'). Caller-chosen identifier.
        task_id: ID of the task to retrieve (for example, 'example-task-id'). Caller-chosen identifier.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/lakes/{lake_id}/tasks/{task_id}"
    )

    try:
        response = client.get_task(name=name)
        print(f"Task name: {response.name}")
        print(f"Task state: {response.state.name}")
        print(f"Creation time: {response.create_time}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get task {task_id} in lake {lake_id} "
            f"(project={project_id}, location={location_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_dataplexservice_task_get]