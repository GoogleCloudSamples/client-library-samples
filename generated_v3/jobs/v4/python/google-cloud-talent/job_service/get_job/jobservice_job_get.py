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

# [START jobs_v4_jobservice_job_get]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4

client = talent_v4.JobServiceClient()


def get_job(project_id: str, tenant_id: str, job_id: str) -> None:
    """Use the get_job method

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The caller-specified or server-generated identifier of the tenant.
        job_id: The server-generated ID of the job, obtained from an existing job creation or list response.
    """
    name = f"projects/{project_id}/tenants/{tenant_id}/jobs/{job_id}"

    request = talent_v4.GetJobRequest(name=name)

    try:
        response = client.get_job(request=request)
        print(f"Job name: {response.name}")
        print(f"Job title: {response.title}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetJob request failed for job {job_id} in tenant {tenant_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4_jobservice_job_get]