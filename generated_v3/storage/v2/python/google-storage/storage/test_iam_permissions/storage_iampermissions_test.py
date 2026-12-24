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

# [START storage_v2_storage_test_iam_permissions]
import sys

from google.api_core import exceptions
from google.cloud import _storage_v2


def test_iam_permissions(project_id: str, bucket_id: str) -> None:
    """Tests IAM permissions on a Cloud Storage bucket.

    Args:
        project_id: The Google Cloud project ID that owns the bucket.
        bucket_id: The name of the Cloud Storage bucket to test permissions against.
    """
    permissions = ["storage.buckets.get"]
    resource = f"projects/_/buckets/{bucket_id}"

    client = _storage_v2.StorageClient()

    try:
        response = client.test_iam_permissions(
            resource=resource,
            permissions=permissions,
        )
        print(f"Tested permissions on resource: {resource}")
        for permission in response.permissions:
            print(f"Granted: {permission}")
    except exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to test IAM permissions for project_id={project_id}, bucket_id={bucket_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END storage_v2_storage_test_iam_permissions]