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

# [START storage_control_move_object]
import sys

import google.api_core.exceptions
from google.cloud import _storage_v2 as storage_v2


def move_object(
    project_id: str,
    bucket_id: str,
    source_object: str,
    destination_object: str,
) -> None:
    """Moves an object within a Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID.
        bucket_id: The ID of the Cloud Storage bucket.
        source_object: The name of the source object to move.
        destination_object: The name of the destination object.
    """
    client = storage_v2.StorageClient()

    bucket = f"projects/_/buckets/{bucket_id}"

    request = storage_v2.MoveObjectRequest(
        bucket=bucket,
        source_object=source_object,
        destination_object=destination_object,
    )

    try:
        response = client.move_object(request=request)
        print(f"Moved object {source_object} to {response.name} in {response.bucket}.")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to move object {source_object} to {destination_object} "
            f"in bucket {bucket_id} (project={project_id}): {e}",
            file=sys.stderr,
        )
        raise
# [END storage_control_move_object]