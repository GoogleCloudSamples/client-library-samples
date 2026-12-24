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

# [START jobs_v4_jobservice_jobs_batchcreate]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4

client = talent_v4.JobServiceClient()


def batch_create_jobs(project_id: str, tenant_id: str, company_id: str) -> None:
    """Use the batch_create_jobs method

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The ID of the tenant under which the jobs are created.
        company_id: The ID of the company listing the jobs.
    """
    parent = f"projects/{project_id}/tenants/{tenant_id}"
    company_name = f"projects/{project_id}/tenants/{tenant_id}/companies/{company_id}"

    jobs = [
        talent_v4.Job(
            company=company_name,
            requisition_id="example-requisition-1",
            title="Software Engineer",
            description="Design and develop software applications.",
        ),
        talent_v4.Job(
            company=company_name,
            requisition_id="example-requisition-2",
            title="Product Manager",
            description="Manage product roadmap and feature delivery.",
        ),
    ]

    try:
        operation = client.batch_create_jobs(parent=parent, jobs=jobs)
        response = operation.result()
        for job_result in response.job_results:
            print(f"Created job: {job_result.job.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check that the requisition ID is unique within the company: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent tenant and company exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: BatchCreateJobs request failed for tenant {tenant_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4_jobservice_jobs_batchcreate]