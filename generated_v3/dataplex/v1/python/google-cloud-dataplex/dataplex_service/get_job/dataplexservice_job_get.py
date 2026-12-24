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

# [START dataplex_v1_dataplexservice_job_get]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataplexServiceClient()


def get_job(location_id: str, lake_id: str, task_id: str, job_id: str, project_id: str) -> None:
    """Retrieve metadata and execution status for a specific Dataplex task job.

    Args:
        location_id: The Google Cloud region where the Dataplex Lake is located (for example, 'us-central1').
        lake_id: The caller-chosen identifier of the Dataplex Lake.
        task_id: The caller-chosen identifier of the Dataplex Task.
        job_id: The server-generated identifier of the Dataplex Job execution.
        project_id: The Google Cloud project ID.
    """
    name = f"projects/{project_id}/locations/{location_id}/lakes/{lake_id}/tasks/{task_id}/jobs/{job_id}"

    try:
        request = dataplex_v1.GetJobRequest(name=name)
        response = client.get_job(request=request)

        print(f"Job name: {response.name}")
        print(f"Job state: {response.state.name}")
        print(f"Start time: {response.start_time}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get job {job_id} in task {task_id}, lake {lake_id}, location {location_id}, project {project_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_dataplexservice_job_get]