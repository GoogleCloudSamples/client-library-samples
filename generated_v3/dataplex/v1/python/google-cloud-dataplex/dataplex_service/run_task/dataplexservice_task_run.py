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

# [START dataplex_v1_dataplexservice_run_task]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataplexServiceClient()


def run_task(location_id: str, lake_id: str, task_id: str, project_id: str) -> None:
    """Run an existing Dataplex task.

    Args:
        location_id: The Google Cloud region where the Dataplex lake is located (for example, 'us-central1').
        lake_id: The identifier of the Dataplex lake.
        task_id: The identifier of the Dataplex task to run.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/lakes/{lake_id}/tasks/{task_id}"

    try:
        request = dataplex_v1.RunTaskRequest(name=name)
        response = client.run_task(request=request)
        print(f"Job Name: {response.job.name}")
        print(f"Job State: {response.job.state.name}")
        print(f"Job UID: {response.job.uid}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to run Dataplex task (project_id={project_id}, "
            f"location_id={location_id}, lake_id={lake_id}, task_id={task_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_dataplexservice_run_task]