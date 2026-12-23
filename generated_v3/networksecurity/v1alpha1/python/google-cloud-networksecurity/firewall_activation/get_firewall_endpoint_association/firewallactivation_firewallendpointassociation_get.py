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

# [START networksecurity_v1alpha1_firewallactivation_firewallendpointassociation_get]
import sys

from google.api_core import exceptions
from google.cloud import network_security_v1alpha1


def get_firewall_endpoint_association(
    project_id: str,
    location_id: str,
    firewall_endpoint_association_id: str,
) -> None:
    """Retrieves a firewall endpoint association.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The zone where the firewall endpoint association is provisioned.
        firewall_endpoint_association_id: The ID of the FirewallEndpointAssociation.
    """
    client = network_security_v1alpha1.FirewallActivationClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"firewallEndpointAssociations/{firewall_endpoint_association_id}"
    )

    try:
        response = client.get_firewall_endpoint_association(name=name)
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Firewall Endpoint: {response.firewall_endpoint}")
        print(f"Network: {response.network}")
        print(f"State: {response.state.name}")
    except exceptions.NotFound as error:
        print(
            f"error: FirewallEndpointAssociation not found for "
            f"project_id={project_id}, location_id={location_id}, "
            f"firewall_endpoint_association_id={firewall_endpoint_association_id}: {error}",
            file=sys.stderr,
        )
        raise
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: Failed to get FirewallEndpointAssociation for "
            f"project_id={project_id}, location_id={location_id}, "
            f"firewall_endpoint_association_id={firewall_endpoint_association_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_firewallactivation_firewallendpointassociation_get]