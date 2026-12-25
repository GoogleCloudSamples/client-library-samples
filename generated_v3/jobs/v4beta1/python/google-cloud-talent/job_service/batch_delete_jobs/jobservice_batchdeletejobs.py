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

# [START jobs_v4beta1_jobservice_jobs_batchdelete]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4beta1

client = talent_v4beta1.JobServiceClient()


def batch_delete_jobs(
    project_id: str, tenant_id: str, company_id: str, requisition_id: str
) -> None:
    """Batch delete jobs matching a filter.

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The ID of the tenant.
        company_id: The ID of the company whose jobs are to be deleted.
        requisition_id: The client-assigned requisition ID of the jobs to be deleted.
    """
    filter = (
        f'companyName = "projects/{project_id}/tenants/{tenant_id}/companies/{company_id}"'
        f' AND requisitionId = "{requisition_id}"'
    )
    parent = f"projects/{project_id}/tenants/{tenant_id}"

    try:
        client.batch_delete_jobs(parent=parent, filter=filter)
        print("Successfully deleted matching jobs.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the tenant, company, and requisition exist and IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: BatchDeleteJobs request failed for company {company_id} and requisition {requisition_id} in tenant {tenant_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4beta1_jobservice_jobs_batchdelete]