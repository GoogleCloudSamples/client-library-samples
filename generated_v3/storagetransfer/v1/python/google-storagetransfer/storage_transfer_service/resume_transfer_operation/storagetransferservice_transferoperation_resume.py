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

# [START storagetransfer_v1_storagetransferservice_resume_transfer_operation]
import sys

import google.api_core.exceptions
from google.cloud import storage_transfer_v1

client = storage_transfer_v1.StorageTransferServiceClient()


def resume_transfer_operation(transfer_operation_id: str) -> None:
    """Use the resume_transfer_operation method.

    Args:
        transfer_operation_id: The server-generated identifier of the transfer
          operation to resume.
    """
    name = f"transferOperations/{transfer_operation_id}"

    request = storage_transfer_v1.ResumeTransferOperationRequest(
        name=name,
    )

    try:
        client.resume_transfer_operation(request=request)
        print(f"Resumed transfer operation: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ResumeTransferOperation request failed for operation {name}: {e}",
            file=sys.stderr,
        )
# [END storagetransfer_v1_storagetransferservice_resume_transfer_operation]