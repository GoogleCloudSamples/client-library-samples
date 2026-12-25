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

# [START storagebatchoperations_v1_storagebatchoperations_job_cancel]
import sys

import google.api_core.exceptions
from google.cloud import storagebatchoperations_v1


def cancel_job(project_id: str, job_id: str) -> None:
    """Cancel a Storage Batch Operations job.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        job_id: The ID of the batch job to cancel (for example, 'example-job-id').
    """
    client = storagebatchoperations_v1.StorageBatchOperationsClient()
    name = f"projects/{project_id}/locations/global/jobs/{job_id}"

    try:
        request = storagebatchoperations_v1.CancelJobRequest(name=name)
        client.cancel_job(request=request)
        print(f"Job ID: {job_id}")
        print(f"Name: {name}")
        print("Status: Cancellation requested")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to cancel job {job_id} in project {project_id}: {exc.message}",
            file=sys.stderr,
        )
        raise
# [END storagebatchoperations_v1_storagebatchoperations_job_cancel]