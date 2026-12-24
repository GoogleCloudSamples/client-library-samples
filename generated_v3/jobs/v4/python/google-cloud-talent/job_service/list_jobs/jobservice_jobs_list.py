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

# [START jobs_v4_jobservice_jobs_list]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4

client = talent_v4.JobServiceClient()


def list_jobs(project_id: str, tenant_id: str, company_id: str) -> None:
    """Lists jobs matching the specified filter under a tenant.

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The tenant ID under the project.
        company_id: The ID of the company whose jobs are to be listed.
    """
    parent = f"projects/{project_id}/tenants/{tenant_id}"
    filter = (
        f'companyName = "projects/{project_id}/tenants/{tenant_id}/companies/{company_id}"'
    )

    request = talent_v4.ListJobsRequest(
        parent=parent,
        filter=filter,
    )

    try:
        response = client.list_jobs(request=request)
        for job in response:
            print(f"Job name: {job.name}")
            print(f"Job title: {job.title}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the parent tenant and company exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPIError as e:
        print(
            f"Error: ListJobs request failed for company {company_id} in tenant {tenant_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4_jobservice_jobs_list]