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

# [START storagebatchoperations_v1_storagebatchoperations_bucketoperations_list]
import sys

from google.api_core import exceptions
from google.cloud import storagebatchoperations_v1


def list_bucket_operations(project_id: str, job_id: str, location_id: str) -> None:
    """Lists bucket operations for a specified batch job.

    Args:
        project_id: The Google Cloud project ID.
        job_id: The unique identifier of the batch job.
        location_id: The location of the batch job.
    """
    client = storagebatchoperations_v1.StorageBatchOperationsClient()
    parent = f"projects/{project_id}/locations/{location_id}/jobs/{job_id}"

    try:
        page_result = client.list_bucket_operations(parent=parent)
        found = False
        for operation in page_result:
            print(f"Bucket operation: {operation.name}")
            found = True
        if not found:
            print(f"No bucket operations found for job: {job_id}")
    except exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListBucketOperations failed for job {job_id} in project {project_id} and location {location_id}: {e}",
            file=sys.stderr,
        )
# [END storagebatchoperations_v1_storagebatchoperations_bucketoperations_list]