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

# [START jobs_v4beta1_jobservice_jobs_list]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4beta1

client = talent_v4beta1.JobServiceClient()


def list_jobs(project_id: str, tenant_id: str, company_id: str) -> None:
    """Use the list_jobs method

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id')
        tenant_id: ID of the Tenant (for example, 'example-tenant-id')
        company_id: The ID of the company to list jobs for.
    """
    parent = f"projects/{project_id}/tenants/{tenant_id}"
    filter = f'companyName = "projects/{project_id}/tenants/{tenant_id}/companies/{company_id}"'

    request = talent_v4beta1.ListJobsRequest(
        parent=parent,
        filter=filter,
    )

    try:
        response = client.list_jobs(request=request)
        for job in response:
            print(f"Job name: {job.name}")
            print(f"Job requisition ID: {job.requisition_id}")
            print(f"Job title: {job.title}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the project, tenant, and company exist and the identifiers are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListJobs request failed for company {company_id} under tenant {tenant_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4beta1_jobservice_jobs_list]