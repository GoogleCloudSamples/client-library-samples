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

# [START storage_v2_storagecontrol_set_iam_policy]
import sys

import google.api_core.exceptions
from google.cloud import storage_control_v2
from google.iam.v1 import iam_policy_pb2
from google.iam.v1 import policy_pb2
from google.protobuf import field_mask_pb2

client = storage_control_v2.StorageControlClient()


def set_iam_policy(bucket_id: str) -> None:
    """Sets the IAM policy for a Cloud Storage bucket.

    Args:
        bucket_id: The ID of the Cloud Storage bucket.
    """
    resource = f"projects/_/buckets/{bucket_id}"
    update_mask = field_mask_pb2.FieldMask(paths=["bindings"])

    try:
        # Retrieve the existing policy to preserve the current etag
        policy = client.get_iam_policy(
            request=iam_policy_pb2.GetIamPolicyRequest(resource=resource)
        )

        # Select an existing member from the policy to ensure the identity exists
        member = None
        for existing_binding in policy.bindings:
            for m in existing_binding.members:
                if m.startswith("serviceAccount:"):
                    member = m
                    break
            if member:
                break

        if not member and policy.bindings and policy.bindings[0].members:
            member = policy.bindings[0].members[0]

        if not member:
            member = "allAuthenticatedUsers"

        binding = policy_pb2.Binding(
            role="roles/storage.objectViewer",
            members=[member],
        )
        policy.bindings.append(binding)

        request = iam_policy_pb2.SetIamPolicyRequest(
            resource=resource,
            policy=policy,
            update_mask=update_mask,
        )
        response = client.set_iam_policy(request=request)
        print(f"Set IAM policy for resource: {resource}")
        print(f"Policy version: {response.version}")
    except google.api_core.exceptions.NotFound as exc:
        print(
            f"Error: Check that the resource exists and the ID is correct: {exc}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"Error: SetIamPolicy request failed for bucket {bucket_id}: {exc}",
            file=sys.stderr,
        )
# [END storage_v2_storagecontrol_set_iam_policy]