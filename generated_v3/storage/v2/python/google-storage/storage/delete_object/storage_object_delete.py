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

# [START storage_v2_storage_object_delete]
import sys

import google.api_core.exceptions
from google.cloud import storage

client = storage.Client()


def delete_object(project_id: str, bucket_id: str, object_id: str) -> None:
    """Deletes an object in a Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID.
        bucket_id: The identifier of the Cloud Storage bucket.
        object_id: The name of the finalized Cloud Storage object to delete.
    """
    bucket = f"projects/{project_id}/buckets/{bucket_id}"

    try:
        storage_bucket = client.bucket(bucket_id)
        blob = storage_bucket.blob(object_id)
        blob.delete()
        print(f"Deleted object {object_id} from bucket {bucket_id}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: DeleteObject request failed for object {object_id} in bucket {bucket_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END storage_v2_storage_object_delete]