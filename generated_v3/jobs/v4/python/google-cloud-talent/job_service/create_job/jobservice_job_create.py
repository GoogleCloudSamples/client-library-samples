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

# [START jobs_v4_jobservice_job_create]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4

client = talent_v4.JobServiceClient()


def create_job(project_id: str, tenant_id: str, company_id: str) -> None:
    """Creates a job under the specified tenant and company.

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The ID of the tenant under which the job is created.
        company_id: The ID of the company listing the job.
    """
    job = talent_v4.Job(
        company=f"projects/{project_id}/tenants/{tenant_id}/companies/{company_id}",
        requisition_id="job-requisition-1",
        title="Software Engineer",
        description=(
            "Software Engineer position responsible for building cloud"
            " applications."
        ),
    )
    parent = f"projects/{project_id}/tenants/{tenant_id}"

    try:
        response = client.create_job(parent=parent, job=job)
        print(f"Created job: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the requisition ID is unique within the tenant: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateJob request failed for tenant {tenant_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4_jobservice_job_create]