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

# [START networksecurity_v1alpha1_firewallactivation_firewallendpoint_get]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1


def get_firewall_endpoint(
    project_id: str, location_id: str, firewall_endpoint_id: str
) -> None:
    """Retrieves a firewall endpoint.

    Args:
        project_id: Google Cloud project ID.
        location_id: Zone or region for the firewall endpoint.
        firewall_endpoint_id: Identifier of the firewall endpoint.
    """
    client = network_security_v1alpha1.FirewallActivationClient()

    name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"firewallEndpoints/{firewall_endpoint_id}"
    )

    try:
        response = client.get_firewall_endpoint(name=name)
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to get firewall endpoint project_id={project_id} "
            f"location={location_id} firewall_endpoint_id={firewall_endpoint_id}: {error}",
            file=sys.stderr,
        )
        raise

    print(f"Resource ID: {response.name}")
    print(f"Creation Date: {response.create_time}")
    print(f"Billing Project ID: {response.billing_project_id}")
    print(f"Reconciling: {response.reconciling}")
    print(f"State: {response.state.name}")
# [END networksecurity_v1alpha1_firewallactivation_firewallendpoint_get]