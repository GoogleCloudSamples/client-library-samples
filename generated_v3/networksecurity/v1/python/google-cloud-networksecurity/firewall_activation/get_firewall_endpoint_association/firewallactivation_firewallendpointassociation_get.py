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

# [START networksecurity_v1_firewallactivation_firewallendpointassociation_get]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1


def get_firewall_endpoint_association(
    project_id: str, location_id: str, firewall_endpoint_association_id: str
) -> None:
    """Retrieves a firewall endpoint association.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region or location for the firewall endpoint association.
        firewall_endpoint_association_id: The identifier of the firewall endpoint association.
    """
    client = network_security_v1.FirewallActivationClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"firewallEndpointAssociations/{firewall_endpoint_association_id}"
    )

    request = network_security_v1.GetFirewallEndpointAssociationRequest(
        name=name,
    )

    try:
        response = client.get_firewall_endpoint_association(request=request)
        print(f"Retrieved association: {response.name}")
        print(f"Creation date: {response.create_time}")
        print(f"Firewall endpoint: {response.firewall_endpoint}")
        print(f"Network: {response.network}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: failed to get firewall endpoint association "
            f"project_id={project_id} location_id={location_id} "
            f"firewall_endpoint_association_id={firewall_endpoint_association_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END networksecurity_v1_firewallactivation_firewallendpointassociation_get]