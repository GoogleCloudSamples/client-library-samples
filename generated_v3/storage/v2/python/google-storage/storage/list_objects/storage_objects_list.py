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

# [START storage_v2_storage_objects_list]
import sys

import google.api_core.exceptions
from google.cloud import storage

client = storage.Client()


def list_objects(project_id: str, bucket_id: str) -> None:
    """Lists objects in the specified Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID.
        bucket_id: The caller-chosen identifier of the Cloud Storage bucket.
    """
    parent = f"projects/{project_id}/buckets/{bucket_id}"

    try:
        blobs = client.list_blobs(bucket_id)

        for storage_object in blobs:
            print(f"Object: {storage_object.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the bucket exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: ListObjects request failed for bucket {bucket_id} in project {project_id}: {exc}",
            file=sys.stderr,
        )
# [END storage_v2_storage_objects_list]