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

# [START storagetransfer_v1_storagetransferservice_transferjob_get]
import sys

import google.api_core.exceptions
from google.cloud import storage_transfer_v1

client = storage_transfer_v1.StorageTransferServiceClient()


def get_transfer_job(project_id: str, transfer_job_id: str) -> None:
    """Use the get_transfer_job method

    Args:
        project_id: The ID of the Google Cloud project that owns the transfer job.
        transfer_job_id: The ID of the transfer job.
    """
    job_name = f"transferJobs/{transfer_job_id}"

    request = storage_transfer_v1.GetTransferJobRequest(
        job_name=job_name,
        project_id=project_id,
    )

    try:
        response = client.get_transfer_job(request=request)
        print(f"Retrieved transfer job: {response.name}")
        print(f"Status: {response.status.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the transfer job exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetTransferJob request failed for transfer job {transfer_job_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END storagetransfer_v1_storagetransferservice_transferjob_get]