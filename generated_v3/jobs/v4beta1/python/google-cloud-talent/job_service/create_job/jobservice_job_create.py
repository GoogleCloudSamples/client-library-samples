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

# [START jobs_v4beta1_jobservice_job_create]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4beta1

client = talent_v4beta1.JobServiceClient()


def create_job(project_id: str, tenant_id: str, company_id: str) -> None:
    """Use the create_job method

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The tenant ID.
        company_id: The ID of the company listing the job.
    """
    parent = f"projects/{project_id}/tenants/{tenant_id}"
    job = talent_v4beta1.Job(
        company=f"{parent}/companies/{company_id}",
        requisition_id="job_req_123",
        title="Software Engineer",
        description="Software Engineer responsible for designing and developing cloud applications.",
    )

    try:
        response = client.create_job(parent=parent, job=job)
        print(f"Created job: {response.name}")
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
            f"Error: CreateJob request failed for project {project_id}, tenant {tenant_id}, company {company_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4beta1_jobservice_job_create]