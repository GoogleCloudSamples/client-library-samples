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

# [START networksecurity_v1_firewallactivation_firewallendpointassociations_list]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1


def list_firewall_endpoint_associations(
    project_id: str, location_id: str
) -> None:
    """Lists firewall endpoint associations in a specific project and zone.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud zone for the firewall endpoint
            associations (for example, 'us-central1-a').
    """
    client = network_security_v1.FirewallActivationClient()

    parent = f"projects/{project_id}/locations/{location_id}"

    request = network_security_v1.ListFirewallEndpointAssociationsRequest(
        parent=parent,
    )

    try:
        response = client.list_firewall_endpoint_associations(request=request)
        count = 0
        for association in response:
            count += 1
            print(f"Association: {association.name}")
            print(f"  Firewall endpoint: {association.firewall_endpoint}")
            print(f"  Network: {association.network}")
            print(f"  State: {association.state}")
        if count == 0:
            print(f"No firewall endpoint associations found in {parent}.")
    except google.api_core.exceptions.GoogleAPICallError as exc:
        print(
            f"error: failed to list firewall endpoint associations for project={project_id}, location={location_id}: {exc}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1_firewallactivation_firewallendpointassociations_list]