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

# [START storage_v2_storage_rewrite_object]
import sys

import google.api_core.exceptions
from google.cloud import storage


def rewrite_object(
    destination_name: str,
    destination_bucket: str,
    source_bucket: str,
    source_object: str,
) -> None:
    """Rewrites an object to a destination bucket and object name.

    Args:
        destination_name: The name of the destination object.
        destination_bucket: The name or resource path of the destination bucket.
        source_bucket: The name or resource path of the source bucket.
        source_object: The name of the source object.
    """
    try:
        client = storage.Client()
        src_bucket = client.bucket(source_bucket.split("/")[-1])
        src_blob = src_bucket.blob(source_object)
        dest_bucket = client.bucket(destination_bucket.split("/")[-1])
        dest_blob = dest_bucket.blob(destination_name)

        token = None
        while True:
            token, _, _ = dest_blob.rewrite(src_blob, token=token)
            if token is None:
                break

        print(f"Rewritten object: {dest_blob.name}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: RewriteObject operation failed for source object {source_object} in bucket {source_bucket} "
            f"to destination {destination_name} in bucket {destination_bucket}: {exc}",
            file=sys.stderr,
        )
# [END storage_v2_storage_rewrite_object]