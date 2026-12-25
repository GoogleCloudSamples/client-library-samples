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

# [START networksecurity_v1_networksecurity_authorizationpolicy_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1
from google.protobuf import field_mask_pb2

client = network_security_v1.NetworkSecurityClient()


def update_authorization_policy(
    project_id: str, location_id: str, authorization_policy_id: str
) -> None:
    """Use the update_authorization_policy method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The location of the authorization policy.
        authorization_policy_id: The identifier of the authorization policy to update.
    """
    policy_name = (
        f"projects/{project_id}/locations/{location_id}/authorizationPolicies/"
        f"{authorization_policy_id}"
    )
    authorization_policy = network_security_v1.AuthorizationPolicy(
        name=policy_name,
        description="Updated authorization policy description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_authorization_policy(
            authorization_policy=authorization_policy,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated authorization policy: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            "Error: UpdateAuthorizationPolicy request failed for authorization"
            f" policy {authorization_policy_id} in location {location_id} and"
            f" project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networksecurity_v1_networksecurity_authorizationpolicy_update]