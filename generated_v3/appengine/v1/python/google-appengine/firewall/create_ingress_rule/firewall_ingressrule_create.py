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

# [START appengine_v1_firewall_ingressrule_create]
import sys

import google.api_core.exceptions
from google.cloud import appengine_admin_v1


def create_ingress_rule(project_id: str) -> None:
    """Creates an ingress rule for an App Engine application.

    Args:
        project_id: The Google Cloud project ID hosting the App Engine application.
    """
    client = appengine_admin_v1.FirewallClient()

    parent = f"apps/{project_id}"
    rule = appengine_admin_v1.FirewallRule(
        priority=1000,
        action=appengine_admin_v1.FirewallRule.Action.ALLOW,
        source_range="192.168.1.0/24",
        description="Allow traffic from local subnet",
    )

    request = appengine_admin_v1.CreateIngressRuleRequest(
        parent=parent,
        rule=rule,
    )

    try:
        response = client.create_ingress_rule(request=request)
        print(f"Created ingress rule: {response.priority}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that a rule with this priority does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateIngressRule request failed for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END appengine_v1_firewall_ingressrule_create]