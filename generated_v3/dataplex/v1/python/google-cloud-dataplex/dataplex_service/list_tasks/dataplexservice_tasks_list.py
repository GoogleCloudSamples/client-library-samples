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

# [START dataplex_v1_dataplexservice_tasks_list]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataplexServiceClient()


def list_tasks(location_id: str, lake_id: str, project_id: str) -> None:
    """Lists tasks in a Dataplex lake.

    Args:
        location_id: The Google Cloud region where the lake is located (for example, 'us-central1').
        lake_id: The identifier of the Dataplex lake (for example, 'example-lake'). Must start with a letter, end with an alphanumeric character, and contain only lowercase letters, numbers, and hyphens.
        project_id: The Google Cloud project ID.
    """
    parent = f"projects/{project_id}/locations/{location_id}/lakes/{lake_id}"

    try:
        request = dataplex_v1.ListTasksRequest(parent=parent)
        tasks = client.list_tasks(request=request)

        for task in tasks:
            print(f"Task name: {task.name}")
            print(f"Task state: {task.state.name}")
    except google.api_core.exceptions.GoogleAPIError as exception:
        print(
            f"error: failed to list tasks for project_id={project_id}, "
            f"location_id={location_id}, lake_id={lake_id}: {exception}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_dataplexservice_tasks_list]