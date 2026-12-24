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

# [START storagetransfer_v1_storagetransferservice_transferjobs_list]
import sys

import google.api_core.exceptions
from google.cloud import storage_transfer_v1

client = storage_transfer_v1.StorageTransferServiceClient()


def list_transfer_jobs(project_id: str) -> None:
    """Lists transfer jobs in a Google Cloud project.

    Args:
        project_id: The ID of the Google Cloud project whose transfer jobs are to be listed.
    """
    filter = f'{{"projectId":"{project_id}"}}'

    request = storage_transfer_v1.ListTransferJobsRequest(
        filter=filter,
    )

    try:
        jobs = client.list_transfer_jobs(request=request)
        for job in jobs:
            print(f"Transfer job name: {job.name}")
            print(f"Transfer job status: {job.status.name}")
    except google.api_core.exceptions.InvalidArgument as e:
        print(
            f"Error: Check that the filter and project ID are valid: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListTransferJobs request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END storagetransfer_v1_storagetransferservice_transferjobs_list]