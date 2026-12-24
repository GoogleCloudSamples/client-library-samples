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

# [START storage_v2_storage_start_resumable_write]
import sys

import google.api_core.exceptions
import google.cloud._storage_v2 as storage_v2


def start_resumable_write(project_id: str, bucket_id: str, object_id: str) -> None:
    """Starts a resumable write for an object in a Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID containing the destination bucket.
        bucket_id: The name of the Cloud Storage bucket.
        object_id: The name of the destination object to write.
    """
    client = storage_v2.StorageClient()

    # Construct the write specification targeting the destination bucket and object.
    write_object_spec = storage_v2.WriteObjectSpec(
        resource=storage_v2.Object(
            bucket=f"projects/_/buckets/{bucket_id}",
            name=object_id,
        )
    )

    request = storage_v2.StartResumableWriteRequest(
        write_object_spec=write_object_spec,
    )

    try:
        response = client.start_resumable_write(request=request)
        print(f"Resumable write initialized. Upload ID: {response.upload_id}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: start_resumable_write failed for project_id={project_id}, "
            f"bucket_id={bucket_id}, object_id={object_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END storage_v2_storage_start_resumable_write]