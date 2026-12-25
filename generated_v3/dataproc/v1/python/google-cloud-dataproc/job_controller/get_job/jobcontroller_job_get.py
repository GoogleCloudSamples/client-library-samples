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

# [START dataproc_v1_jobcontroller_job_get]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def get_job(project_id: str, region: str, job_id: str) -> None:
    """Gets a Dataproc job by project, region, and job ID.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        region: The Google Cloud region where the job is located (for example, 'us-central1').
        job_id: ID of the job (for example, 'example-job-id').
    """
    api_endpoint = (
        "dataproc.googleapis.com:443"
        if region == "global"
        else f"{region}-dataproc.googleapis.com:443"
    )
    client = dataproc_v1.JobControllerClient(
        client_options={"api_endpoint": api_endpoint}
    )

    request = dataproc_v1.GetJobRequest(
        project_id=project_id,
        region=region,
        job_id=job_id,
    )

    try:
        response = client.get_job(request=request)
        print(f"Job ID: {response.reference.job_id}")
        print(f"Job status: {response.status.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get job {job_id} in project {project_id}, region {region}: {e}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_jobcontroller_job_get]