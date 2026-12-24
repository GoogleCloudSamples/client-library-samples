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

# [START dataproc_v1_jobcontroller_jobs_list]
import sys

import google.api_core.exceptions
from google.cloud import dataproc_v1


def list_jobs(project_id: str, region: str) -> None:
    """List Dataproc jobs in a specified project and region.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        region: The Google Cloud region where the service is located (for example, 'us-central1').
    """
    api_endpoint = (
        "dataproc.googleapis.com"
        if region == "global"
        else f"{region}-dataproc.googleapis.com"
    )
    client = dataproc_v1.JobControllerClient(
        client_options={"api_endpoint": api_endpoint}
    )
    try:
        request = dataproc_v1.ListJobsRequest(
            project_id=project_id,
            region=region,
        )
        page_result = client.list_jobs(request=request)
        for job in page_result:
            print(f"Job ID: {job.reference.job_id}")
            print(f"Status: {job.status.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to list Dataproc jobs for project_id={project_id!r}, region={region!r}: {e}",
            file=sys.stderr,
        )
        raise
# [END dataproc_v1_jobcontroller_jobs_list]