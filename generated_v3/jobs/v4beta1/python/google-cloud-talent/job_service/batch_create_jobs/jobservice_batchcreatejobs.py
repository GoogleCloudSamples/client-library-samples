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

# [START jobs_v4beta1_jobservice_jobs_batchcreate]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4beta1

client = talent_v4beta1.JobServiceClient()


def batch_create_jobs(project_id: str, tenant_id: str, company_id: str) -> None:
    """Use the batch_create_jobs method

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The server-generated ID of the tenant. Read it from an existing tenant.
        company_id: The server-generated ID of the company listing the jobs. Read it from an existing company.
    """
    parent = f"projects/{project_id}/tenants/{tenant_id}"
    company_name = (
        f"projects/{project_id}/tenants/{tenant_id}/companies/{company_id}"
    )

    jobs = [
        talent_v4beta1.Job(
            company=company_name,
            requisition_id="example-job-requisition-id-1",
            title="Software Engineer",
            description="Develop and maintain software applications.",
        ),
    ]

    try:
        operation = client.batch_create_jobs(parent=parent, jobs=jobs)
        print("Waiting for batch creation operation to complete...")
        response = operation.result()
        for job_result in response.job_results:
            print(f"Created job: {job_result.job.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Check that the requisition ID is unique: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: BatchCreateJobs request failed for company {company_id} in tenant {tenant_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4beta1_jobservice_jobs_batchcreate]