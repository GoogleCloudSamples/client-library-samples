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

# [START networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionpolicy_create]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1


def create_service_connection_policy(
    project_id: str,
    location_id: str,
    service_connection_policy_id: str,
    network_id: str,
    subnetwork_id: str,
) -> None:
    """Creates a service connection policy in Google Cloud Network Connectivity.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location (region) for the service connection policy.
        service_connection_policy_id: The ID of the service connection policy to create.
        network_id: The resource ID of the consumer VPC network.
        subnetwork_id: The resource ID of the subnetwork for Private Service Connect IP allocation.
    """
    client = networkconnectivity_v1.CrossNetworkAutomationServiceClient()

    parent = f"projects/{project_id}/locations/{location_id}"
    psc_config = networkconnectivity_v1.ServiceConnectionPolicy.PscConfig(
        subnetworks=[
            f"projects/{project_id}/regions/{location_id}/subnetworks/{subnetwork_id}"
        ],
    )
    service_connection_policy = networkconnectivity_v1.ServiceConnectionPolicy(
        network=f"projects/{project_id}/global/networks/{network_id}",
        service_class="gcp-memorystore-redis",
        psc_config=psc_config,
    )

    try:
        operation = client.create_service_connection_policy(
            parent=parent,
            service_connection_policy_id=service_connection_policy_id,
            service_connection_policy=service_connection_policy,
        )
        response = operation.result()
        print(f"Resource ID: {response.name}")
        print(f"Creation Date: {response.create_time}")
        print(f"Infrastructure: {response.infrastructure.name}")
        print(f"Network: {response.network}")
        print(f"Service Class: {response.service_class}")
    except google.api_core.exceptions.GoogleAPIError as exc:
        print(
            f"error: failed to create service connection policy "
            f"(project_id={project_id}, location_id={location_id}, "
            f"service_connection_policy_id={service_connection_policy_id}, "
            f"network_id={network_id}, subnetwork_id={subnetwork_id}): {exc}",
            file=sys.stderr,
        )
        raise


# [END networkconnectivity_v1_crossnetworkautomationservice_serviceconnectionpolicy_create]