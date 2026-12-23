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

# [START appengine_v1_firewall_ingressrules_batchupdate]
import sys

import google.api_core.exceptions
from google.cloud import appengine_admin_v1

client = appengine_admin_v1.FirewallClient()


def batch_update_ingress_rules(project_id: str) -> None:
    """Use the batch_update_ingress_rules method

    Args:
        project_id: The Google Cloud project ID of the App Engine application.
    """
    ingress_rules = [
        appengine_admin_v1.FirewallRule(
            priority=1000,
            action=appengine_admin_v1.FirewallRule.Action.ALLOW,
            source_range="*",
            description="Default allow rule",
        )
    ]

    parent = f"apps/{project_id}/firewall/ingressRules"
    request = appengine_admin_v1.BatchUpdateIngressRulesRequest(
        name=parent,
        ingress_rules=ingress_rules,
    )

    try:
        response = client.batch_update_ingress_rules(request=request)
        print(f"Updated {len(response.ingress_rules)} ingress rule(s).")
        for rule in response.ingress_rules:
            print(
                f"Rule priority: {rule.priority}, action: {rule.action.name}, "
                f"source: {rule.source_range}, description: {rule.description}"
            )
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the App Engine application exists and the project ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: BatchUpdateIngressRules request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END appengine_v1_firewall_ingressrules_batchupdate]