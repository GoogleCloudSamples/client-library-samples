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

# [START networksecurity_v1_networksecurity_authzpolicy_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1
from google.protobuf import field_mask_pb2

client = network_security_v1.NetworkSecurityClient()


def update_authz_policy(
    project_id: str, location_id: str, authz_policy_id: str
) -> None:
    """Updates an authorization policy description using an update mask.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region or 'global') where the
          authorization policy resides.
        authz_policy_id: The user-provided or existing ID of the authorization
          policy to update.
    """
    authz_policy = network_security_v1.AuthzPolicy(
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
        print(f"Description: {response.description}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: update_authz_policy failed for project_id={project_id}, "
            f"location_id={location_id}, authz_policy_id={authz_policy_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_networksecurity_authzpolicy_update]