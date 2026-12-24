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

# [START appengine_v1_firewall_ingressrule_update]
import sys

import google.api_core.exceptions
from google.cloud import appengine_admin_v1
from google.protobuf import field_mask_pb2

client = appengine_admin_v1.FirewallClient()


def update_ingress_rule(project_id: str, ingress_rule_id: str) -> None:
    """Use the update_ingress_rule method

    Args:
        project_id: The ID of the Google Cloud project hosting the App Engine application.
        ingress_rule_id: The identifier (priority number) of the firewall ingress rule to update, either caller-specified at creation or assigned by the server (for example, '100').
    """
    name = f"apps/{project_id}/firewall/ingressRules/{ingress_rule_id}"
    rule = appengine_admin_v1.FirewallRule(
        description="Updated ingress rule description"
    )
    update_mask = field_mask_pb2.FieldMask(paths=["description"])

    request = appengine_admin_v1.UpdateIngressRuleRequest(
        name=name,
        rule=rule,
        update_mask=update_mask,
    )

    try:
        response = client.update_ingress_rule(request=request)
        print(
            f"Updated ingress rule with priority {response.priority}: {response.description}"
        )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: UpdateIngressRule request failed for ingress rule {ingress_rule_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END appengine_v1_firewall_ingressrule_update]