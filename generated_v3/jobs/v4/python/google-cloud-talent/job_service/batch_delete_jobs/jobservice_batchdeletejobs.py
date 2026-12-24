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

# [START jobs_v4_jobservice_jobs_batchdelete]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4

client = talent_v4.JobServiceClient()


def batch_delete_jobs(project_id: str, tenant_id: str, job_id: str) -> None:
    """Deletes jobs in a batch operation.

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The caller-chosen or server-generated ID of the tenant. If server-generated, read from an existing tenant.
        job_id: The server-generated ID of the job to delete, read from an existing job.
    """
    parent = f"projects/{project_id}/tenants/{tenant_id}"
    names = [f"projects/{project_id}/tenants/{tenant_id}/jobs/{job_id}"]

    try:
        operation = client.batch_delete_jobs(parent=parent, names=names)
        operation.result()
        print("Batch delete jobs operation completed successfully.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the parent tenant and jobs exist and that the IDs are correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: BatchDeleteJobs operation failed for job {job_id} in tenant {tenant_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4_jobservice_jobs_batchdelete]