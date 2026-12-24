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

# [START networksecurity_v1alpha1_networksecurity_gatewaysecuritypolicyrule_get]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1

client = network_security_v1alpha1.NetworkSecurityClient()


def get_gateway_security_policy_rule(
    project_id: str,
    location_id: str,
    gateway_security_policy_id: str,
    rule_id: str,
) -> None:
    """Retrieve a GatewaySecurityPolicyRule resource.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the resource is located.
        gateway_security_policy_id: The ID of the parent GatewaySecurityPolicy.
        rule_id: The ID of the GatewaySecurityPolicyRule to retrieve.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"gatewaySecurityPolicies/{gateway_security_policy_id}/rules/{rule_id}"
    )

    request = network_security_v1alpha1.GetGatewaySecurityPolicyRuleRequest(
        name=name
    )

    try:
        response = client.get_gateway_security_policy_rule(request=request)
        print(f"Retrieved Gateway Security Policy Rule: {response.name}")
        print(f"Rule priority: {response.priority}")
        print(f"Rule enabled: {response.enabled}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"error: GatewaySecurityPolicyRule not found for project_id={project_id} "
            f"location={location_id} gateway_security_policy_id={gateway_security_policy_id} "
            f"rule_id={rule_id}: {e}",
            file=sys.stderr,
        )
        raise
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: get_gateway_security_policy_rule failed for project_id={project_id} "
            f"location={location_id} gateway_security_policy_id={gateway_security_policy_id} "
            f"rule_id={rule_id}: {e}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_networksecurity_gatewaysecuritypolicyrule_get]