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

# [START jobs_v4beta1_jobservice_job_delete]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4beta1

client = talent_v4beta1.JobServiceClient()


def delete_job(project_id: str, tenant_id: str, job_id: str) -> None:
    """Deletes an existing job.

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The ID of the tenant that owns the job.
        job_id: The server-generated ID of the job to delete.
    """
    name = f"projects/{project_id}/tenants/{tenant_id}/jobs/{job_id}"

    try:
        client.delete_job(name=name)
        print(f"Deleted job: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the job exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteJob request failed for job {job_id} under tenant {tenant_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4beta1_jobservice_job_delete]