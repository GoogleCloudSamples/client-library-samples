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

# [START jobs_v4_jobservice_jobs_batchupdate]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4

client = talent_v4.JobServiceClient()


def batch_update_jobs(project_id: str, tenant_id: str) -> None:
    """Updates multiple jobs in a single batch operation.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        tenant_id: ID of the Tenant (for example, 'example-tenant-id').
    """
    parent = f"projects/{project_id}/tenants/{tenant_id}"
    jobs = [
        talent_v4.Job(
            name=f"{parent}/jobs/example-job-id",
            company=f"{parent}/companies/example-company-id",
            title="Senior Software Engineer",
            description="Lead software engineering initiatives and development.",
        )
    ]

    try:
        operation = client.batch_update_jobs(parent=parent, jobs=jobs)
        response = operation.result()
        for job_result in response.job_results:
            print(f"Updated job: {job_result.job.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the tenant and jobs exist and the identifiers are correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: BatchUpdateJobs request failed for tenant {tenant_id} in project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END jobs_v4_jobservice_jobs_batchupdate]