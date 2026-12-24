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

# [START servicedirectory_v1beta1_registrationservice_set_iam_policy]
import sys

import google.api_core.exceptions
from google.cloud import servicedirectory_v1beta1
from google.iam.v1 import iam_policy_pb2
from google.iam.v1 import policy_pb2
from google.protobuf import field_mask_pb2

client = servicedirectory_v1beta1.RegistrationServiceClient()


def set_iam_policy(project_id: str, location_id: str, namespace_id: str) -> None:
    """Sets the IAM policy for a Service Directory namespace.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location ID (for example, 'us-central1').
        namespace_id: The Resource ID of the namespace. Must be 1-63 characters long,
            start with a lowercase letter, and contain only lowercase letters, digits,
            or dashes, ending with a lowercase letter or digit.
    """
    resource = f"projects/{project_id}/locations/{location_id}/namespaces/{namespace_id}"
    policy = policy_pb2.Policy(
        bindings=[
            policy_pb2.Binding(
                role="roles/servicedirectory.viewer",
                members=[f"serviceAccount:example-service-account@{project_id}.iam.gserviceaccount.com"],
            )
        ]
    )
    update_mask = field_mask_pb2.FieldMask(paths=["bindings"])

    request = iam_policy_pb2.SetIamPolicyRequest(
        resource=resource,
        policy=policy,
        update_mask=update_mask,
    )

    try:
        response = client.set_iam_policy(request=request)
        print(f"Applied IAM policy to {resource}")
        print(f"ETag: {response.etag.hex()}")
        for binding in response.bindings:
            print(f"Role: {binding.role}, Members: {binding.members}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to set IAM policy for project={project_id} location={location_id} namespace={namespace_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END servicedirectory_v1beta1_registrationservice_set_iam_policy]