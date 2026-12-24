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

# [START networksecurity_v1alpha1_firewallactivation_firewallendpointassociation_update]
import sys

import google.api_core.exceptions
from google.cloud import network_security_v1alpha1
from google.protobuf import field_mask_pb2


def update_firewall_endpoint_association(
    project_id: str, location_id: str, firewall_endpoint_association_id: str
) -> None:
    """Updates the labels of a firewall endpoint association.

    Args:
        project_id: The Google Cloud project ID where the firewall endpoint
          association exists.
        location_id: The Google Cloud location of the firewall endpoint
          association.
        firewall_endpoint_association_id: The identifier of the firewall
          endpoint association to update.
    """
    client = network_security_v1alpha1.FirewallActivationClient()

    association_name = (
        f"projects/{project_id}/locations/{location_id}/"
        f"firewallEndpointAssociations/{firewall_endpoint_association_id}"
    )

    firewall_endpoint_association = (
        network_security_v1alpha1.FirewallEndpointAssociation(
            name=association_name,
            labels={"env": "test"},
        )
    )
    update_mask = field_mask_pb2.FieldMask(paths=["labels"])

    try:
        operation = client.update_firewall_endpoint_association(
            firewall_endpoint_association=firewall_endpoint_association,
            update_mask=update_mask,
        )
        response = operation.result()
        print(f"Updated firewall endpoint association: {response.name}")
        print(f"Create time: {response.create_time}")
        print(f"Labels: {dict(response.labels)}")
        print(f"State: {response.state.name}")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to update firewall endpoint association "
            f"'{firewall_endpoint_association_id}' in project '{project_id}' "
            f"and location '{location_id}': {error}",
            file=sys.stderr,
        )
        raise
# [END networksecurity_v1alpha1_firewallactivation_firewallendpointassociation_update]