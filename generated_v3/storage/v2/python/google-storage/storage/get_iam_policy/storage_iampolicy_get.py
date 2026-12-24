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

# [START storage_v2_storage_iampolicy_get]
import sys

import google.api_core.exceptions
from google.cloud import storage


def get_iam_policy(bucket_id: str) -> None:
    """Retrieve the IAM policy for a Cloud Storage bucket.

    Args:
        bucket_id: The identifier of the Cloud Storage bucket (for example, 'example-bucket').
    """
    resource = f"projects/_/buckets/{bucket_id}"

    client = storage.Client()
    bucket = client.bucket(bucket_id)

    try:
        policy = bucket.get_iam_policy()
        print(f"Retrieved IAM policy for bucket: {bucket_id}")
        print(f"Policy version: {policy.version}")
        for binding in policy.bindings or []:
            role = binding["role"] if isinstance(binding, dict) else binding.role
            members = (
                binding["members"]
                if isinstance(binding, dict)
                else binding.members
            )
            print(f"Role: {role}")
            for member in members:
                print(f"  Member: {member}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetIamPolicy request failed for bucket {bucket_id}: {e}",
            file=sys.stderr,
        )
# [END storage_v2_storage_iampolicy_get]