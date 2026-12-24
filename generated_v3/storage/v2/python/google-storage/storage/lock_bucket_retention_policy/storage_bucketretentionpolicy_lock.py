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

# [START storage_v2_storage_lock_bucket_retention_policy]
import sys

from google.api_core import exceptions
from google.cloud import _storage_v2 as storage_v2


def lock_bucket_retention_policy(
    project_id: str, bucket_id: str, if_metageneration_match: int
) -> None:
    """Locks the retention policy of an existing Cloud Storage bucket.

    Args:
        project_id: The ID of the Google Cloud project that owns the bucket.
        bucket_id: The ID of the Cloud Storage bucket whose retention policy is
          locked.
        if_metageneration_match: Metageneration value required to match for the
          operation to succeed.
    """
    client = storage_v2.StorageClient()

    bucket = f"projects/_/buckets/{bucket_id}"

    request = storage_v2.LockBucketRetentionPolicyRequest(
        bucket=bucket,
        if_metageneration_match=if_metageneration_match,
    )

    try:
        response = client.lock_bucket_retention_policy(request=request)
        print(f"Bucket: {response.name}")
        print(f"Retention policy locked: {response.retention_policy.is_locked}")
    except exceptions.PreconditionFailed as error:
        print(
            f"error: precondition failed locking retention policy for project={project_id} bucket={bucket_id} if_metageneration_match={if_metageneration_match}: {error.message}",
            file=sys.stderr,
        )
        raise
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to lock retention policy for project={project_id} bucket={bucket_id} if_metageneration_match={if_metageneration_match}: {error.message}",
            file=sys.stderr,
        )
        raise


# [END storage_v2_storage_lock_bucket_retention_policy]