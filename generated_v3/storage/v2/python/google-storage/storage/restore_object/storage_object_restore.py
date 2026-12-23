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

# [START storage_v2_storage_restore_object]
import sys

import google.api_core.exceptions
from google.cloud import _storage_v2 as storage_v2


def restore_object(
    project_id: str, bucket_id: str, generation: str, object: str
) -> None:
    """Restores a soft-deleted object in a Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID.
        bucket_id: The ID of the bucket containing the soft-deleted object.
        generation: The specific generation revision of the soft-deleted object to restore.
        object: The name of the soft-deleted object to restore.
    """
    client = storage_v2.StorageClient()

    bucket = f"projects/_/buckets/{bucket_id}"

    request = storage_v2.RestoreObjectRequest(
        bucket=bucket,
        object_=object,
        generation=int(generation),
    )

    try:
        response = client.restore_object(request=request)
        print(f"Restored object {response.name} at generation {response.generation}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to restore object {object} (generation {generation}) "
            f"in bucket {bucket_id} (project {project_id}): {error}",
            file=sys.stderr,
        )
        raise
# [END storage_v2_storage_restore_object]