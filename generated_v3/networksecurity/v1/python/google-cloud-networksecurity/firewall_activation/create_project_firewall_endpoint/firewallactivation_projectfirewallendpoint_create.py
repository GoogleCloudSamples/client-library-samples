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

# [START networksecurity_v1_firewallactivation_projectfirewallendpoint_create]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1


def create_project_firewall_endpoint(
    firewall_endpoint_id: str, project_id: str, location_id: str
) -> None:
    """Creates a project-scoped firewall endpoint.

    Args:
        firewall_endpoint_id: Unique identifier for the firewall endpoint.
        project_id: Google Cloud project ID.
        location_id: Google Cloud zone (for example, us-central1-a).
    """
    client = network_security_v1.FirewallActivationClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    firewall_endpoint = network_security_v1.FirewallEndpoint(
        description="Project firewall endpoint",
        labels={"environment": "example"},
    )

    try:
        operation = client.create_project_firewall_endpoint(
            parent=parent,
            firewall_endpoint_id=firewall_endpoint_id,
            firewall_endpoint=firewall_endpoint,
        )
        print(f"Created firewall endpoint operation: {operation.operation.name}")
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"error: create_project_firewall_endpoint failed for project_id={project_id}, "
            f"location_id={location_id}, firewall_endpoint_id={firewall_endpoint_id}: {e}",
            file=sys.stderr,
        )
        raise


# [END networksecurity_v1_firewallactivation_projectfirewallendpoint_create]