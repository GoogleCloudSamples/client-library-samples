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

# [START networksecurity_v1beta1_networksecurity_authorizationpolicy_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1beta1
from google.protobuf import field_mask_pb2

client = network_security_v1beta1.NetworkSecurityClient()


def update_authorization_policy(
    project_id: str, location_id: str, authorization_policy_id: str
) -> None:
    """Updates an AuthorizationPolicy resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location where the authorization policy is provisioned (for example, 'global').
        authorization_policy_id: The ID of the AuthorizationPolicy resource to update.
    """
    policy_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"authorizationPolicies/{authorization_policy_id}"
    )

    authorization_policy = network_security_v1beta1.AuthorizationPolicy(
        name=policy_name,
        description="Updated authorization policy description.",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_authorization_policy(
            authorization_policy=authorization_policy,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated authorization policy: {response.name}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update authorization policy {authorization_policy_id} "
            f"in project {project_id} location {location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1beta1_networksecurity_authorizationpolicy_update]