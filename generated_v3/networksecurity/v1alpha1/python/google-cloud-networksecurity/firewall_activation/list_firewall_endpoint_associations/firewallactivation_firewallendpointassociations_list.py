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

# [START networksecurity_v1alpha1_firewallactivation_firewallendpointassociations_list]
import sys

from google.api_core import exceptions
from google.cloud import network_security_v1alpha1


def list_firewall_endpoint_associations(project_id: str, location_id: str) -> None:
    """Lists firewall endpoint associations in a project and zone.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud zone location identifier.
    """
    client = network_security_v1alpha1.FirewallActivationClient()
    parent = f"projects/{project_id}/locations/{location_id}"

    try:
        response = client.list_firewall_endpoint_associations(parent=parent)
        count = 0
        for association in response:
            count += 1
            print(f"Firewall endpoint association: {association.name}")
            print(f"  Creation Date: {association.create_time}")
            print(f"  Firewall Endpoint: {association.firewall_endpoint}")
            print(f"  Network: {association.network}")
            print(f"  State: {association.state}")
        if count == 0:
            print(f"No firewall endpoint associations found in {parent}.")
    except exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list firewall endpoint associations for project_id={project_id} location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_firewallactivation_firewallendpointassociations_list]