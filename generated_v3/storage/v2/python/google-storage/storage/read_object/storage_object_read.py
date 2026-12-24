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

# [START storage_v2_storage_read_object]
import sys

import google.api_core.exceptions
from google.cloud import storage

client = storage.Client()


def read_object(project_id: str, bucket_id: str, object_id: str) -> None:
    """Reads content from an object in a Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID.
        bucket_id: The ID of the Cloud Storage bucket.
        object_id: The name of the object to read from the bucket.
    """
    bucket = f"projects/{project_id}/buckets/{bucket_id}"

    try:
        bucket_obj = client.bucket(bucket_id)
        blob = bucket_obj.blob(object_id)
        content = blob.download_as_bytes()

        print(f"Read {len(content)} bytes from object {object_id}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ReadObject request failed for object {object_id} in bucket {bucket_id} for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END storage_v2_storage_read_object]