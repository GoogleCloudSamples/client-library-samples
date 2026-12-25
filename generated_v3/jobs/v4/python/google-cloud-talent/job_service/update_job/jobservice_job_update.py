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

# [START jobs_v4_jobservice_job_update]
import sys

import google.api_core.exceptions
from google.cloud import talent_v4
from google.protobuf import field_mask_pb2

client = talent_v4.JobServiceClient()


def update_job(project_id: str, tenant_id: str, job_id: str) -> None:
    """Updates the description of an existing job.

    Args:
        project_id: The Google Cloud project ID.
        tenant_id: The tenant ID under which the job exists.
        job_id: The job ID to update.
    """
    job_name = client.job_path(project_id, tenant_id, job_id)
    job = talent_v4.Job(
        name=job_name,
        description="Updated job description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        response = client.update_job(job=job, update_mask=update_mask)
        print(f"Updated job: {response.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the target job exists and the identifier is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: UpdateJob request failed for job {job_id} in tenant {tenant_id} and project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END jobs_v4_jobservice_job_update]