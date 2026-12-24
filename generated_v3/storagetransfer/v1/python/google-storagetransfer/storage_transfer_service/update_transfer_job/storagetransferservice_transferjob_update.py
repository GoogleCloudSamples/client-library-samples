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

# [START storagetransfer_v1_storagetransferservice_transferjob_update]
import sys

import google.api_core.exceptions
from google.cloud import storage_transfer_v1
from google.protobuf import field_mask_pb2

client = storage_transfer_v1.StorageTransferServiceClient()


def update_transfer_job(project_id: str, job_name: str) -> None:
    """Updates a transfer job description using a field mask.

    Args:
        project_id: The ID of the Google Cloud project that owns the transfer job.
        job_name: The name of the transfer job to update, starting with the prefix 'transferJobs/'.
    """
    transfer_job = storage_transfer_v1.TransferJob(
        description="Updated transfer job description"
    )
    update_transfer_job_field_mask = field_mask_pb2.FieldMask(paths=["description"])

    request = storage_transfer_v1.UpdateTransferJobRequest(
        job_name=job_name,
        project_id=project_id,
        transfer_job=transfer_job,
        update_transfer_job_field_mask=update_transfer_job_field_mask,
    )

    try:
        response = client.update_transfer_job(request=request)
        print(f"Updated transfer job: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the transfer job exists and the job name is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateTransferJob failed for job {job_name} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END storagetransfer_v1_storagetransferservice_transferjob_update]