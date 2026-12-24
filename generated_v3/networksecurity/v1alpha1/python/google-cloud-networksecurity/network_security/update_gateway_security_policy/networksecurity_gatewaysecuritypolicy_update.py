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

# [START networksecurity_v1alpha1_networksecurity_gatewaysecuritypolicy_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1
from google.protobuf import field_mask_pb2

client = network_security_v1alpha1.NetworkSecurityClient()


def update_gateway_security_policy(
    project_id: str, location_id: str, gateway_security_policy_id: str
) -> None:
    """Updates an existing GatewaySecurityPolicy resource.

    Args:
        project_id: The Google Cloud project ID hosting the GatewaySecurityPolicy.
        location_id: The location of the GatewaySecurityPolicy (for example, 'global' or a supported region).
        gateway_security_policy_id: The identifier of the GatewaySecurityPolicy to update.
    """
    policy_name = f"projects/{project_id}/locations/{location_id}/gatewaySecurityPolicies/{gateway_security_policy_id}"
    gateway_security_policy = network_security_v1alpha1.GatewaySecurityPolicy(
        name=policy_name,
        description="Updated Gateway Security Policy description",
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    try:
        operation = client.update_gateway_security_policy(
            gateway_security_policy=gateway_security_policy,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated Gateway Security Policy: {response.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: update_gateway_security_policy failed for project_id={project_id}, "
            f"location_id={location_id}, gateway_security_policy_id={gateway_security_policy_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_networksecurity_gatewaysecuritypolicy_update]