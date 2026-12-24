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

# [START appengine_v1_firewall_ingressrule_get]
import sys

import google.api_core.exceptions
from google.cloud import appengine_admin_v1

client = appengine_admin_v1.FirewallClient()


def get_ingress_rule(project_id: str, ingress_rule_id: str) -> None:
    """Use the get_ingress_rule method to retrieve an App Engine firewall ingress rule.

    Args:
        project_id: The Google Cloud project ID hosting the App Engine application.
        ingress_rule_id: The priority or identifier of the App Engine firewall ingress rule to retrieve (for example, '100' or 'default'). Read this from an existing firewall rule or specify the rule priority.
    """
    name = f"apps/{project_id}/firewall/ingressRules/{ingress_rule_id}"

    request = appengine_admin_v1.GetIngressRuleRequest(name=name)

    try:
        response = client.get_ingress_rule(request=request)
        print(f"Retrieved firewall rule priority: {response.priority}")
        print(f"Action: {response.action.name}")
        print(f"Source range: {response.source_range}")
        print(f"Description: {response.description}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Verify that the App Engine application and firewall rule exist and that the identifier is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetIngressRule request failed for rule {ingress_rule_id} in project {project_id}: {e}",
            file=sys.stderr,
        )
# [END appengine_v1_firewall_ingressrule_get]