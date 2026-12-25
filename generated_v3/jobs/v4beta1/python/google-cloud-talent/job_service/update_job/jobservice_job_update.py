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

# [START jobs_v4beta1_jobservice_job_update]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4beta1
from google.protobuf import field_mask_pb2

client = talent_v4beta1.JobServiceClient()


def update_job(project_id: str, tenant_id: str, job_id: str) -> None:
    """Updates an existing job.

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The client-assigned or system-generated ID of the tenant under which the job exists.
        job_id: The server-generated ID of the job to update, retrieved from a previous job creation or list response.
    """
    job_name = f"projects/{project_id}/tenants/{tenant_id}/jobs/{job_id}"
    job = talent_v4beta1.Job(
        name=job_name,
        description="Updated software engineer position with new responsibilities.",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])
    request = talent_v4beta1.UpdateJobRequest(
        job=job,
        update_mask=update_mask,
    )

    try:
        response = client.update_job(request=request)
        print(f"Updated job: {response.name}")
        print(f"Updated description: {response.description}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateJob request failed for job {job_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END jobs_v4beta1_jobservice_job_update]