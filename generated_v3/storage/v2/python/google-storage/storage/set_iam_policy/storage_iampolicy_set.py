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

# [START storage_v2_storage_set_iam_policy]
import sys

import google.api_core.exceptions
from google.cloud import storage


def set_iam_policy(project_id: str, bucket_id: str) -> None:
    """Sets the IAM policy on a Cloud Storage bucket by adding a role binding.

    Args:
        project_id: The Google Cloud project ID.
        bucket_id: The ID of the Cloud Storage bucket (excluding 'projects/*/buckets/').
    """
    resource = f"projects/{project_id}/buckets/{bucket_id}"
    client = storage.Client()

    try:
        bucket = client.bucket(bucket_id)
        policy = bucket.get_iam_policy(requested_policy_version=3)
        policy.bindings.append(
            {
                "role": "roles/storage.objectViewer",
                "members": [
                    f"serviceAccount:{project_id}-compute@developer.gserviceaccount.com"
                ],
            }
        )

        response = bucket.set_iam_policy(policy)
        print(f"Updated IAM policy for {resource} with etag: {response.etag!r}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: SetIamPolicy request failed for bucket {bucket_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END storage_v2_storage_set_iam_policy]