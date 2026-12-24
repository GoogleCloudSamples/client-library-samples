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

# [START networksecurity_v1alpha1_networksecurity_authzpolicy_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1
from google.protobuf import field_mask_pb2

client = network_security_v1alpha1.NetworkSecurityClient()


def update_authz_policy(
    project_id: str, location_id: str, authz_policy_id: str
) -> None:
    """Updates an authorization policy.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the AuthzPolicy (for example, 'global' or a supported region).
        authz_policy_id: The user-provided or existing ID of the AuthzPolicy to update.
    """
    authz_policy = network_security_v1alpha1.AuthzPolicy(
        name=f"projects/{project_id}/locations/{location_id}/authzPolicies/{authz_policy_id}",
        description="Updated authorization policy description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_authz_policy(
            authz_policy=authz_policy,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated authorization policy: {response.name}")
    except google.api_core.exceptions.GoogleAPIError as error:
        print(
            f"error: failed to update AuthzPolicy {authz_policy_id} in project {project_id}, location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_networksecurity_authzpolicy_update]