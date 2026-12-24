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

# [START networkservices_v1_networkservices_tcproute_create]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.NetworkServicesClient()


def create_tcp_route(
    project_id: str, location_id: str, tcp_route_id: str, backend_service_id: str
) -> None:
    """Use the create_tcp_route method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the TcpRoute will be created (for example, 'global' or 'us-central1').
        tcp_route_id: The caller-chosen identifier for the TcpRoute to create.
        backend_service_id: The ID of the existing Compute Engine BackendService to route traffic to.
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    # Build the route destination pointing to the backend service.
    backend_service_name = (
        f"projects/{project_id}/locations/{location_id}/backendServices/{backend_service_id}"
    )
    destination = network_services_v1.TcpRoute.RouteDestination(
        service_name=backend_service_name
    )
    action = network_services_v1.TcpRoute.RouteAction(destinations=[destination])

    # Define matching conditions for incoming traffic.
    match = network_services_v1.TcpRoute.RouteMatch(
        address="0.0.0.0/0",
        port="8080",
    )
    rule = network_services_v1.TcpRoute.RouteRule(
        matches=[match],
        action=action,
    )

    tcp_route = network_services_v1.TcpRoute(rules=[rule])

    try:
        operation = client.create_tcp_route(
            parent=parent,
            tcp_route_id=tcp_route_id,
            tcp_route=tcp_route,
        )
        response = operation.result()
        print(f"Created TCP route: {response.name}")
    except google.api_core.exceptions.AlreadyExists as e:
        print(
            f"Error: Verify that the resource identifier is unique and does not already exist: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: CreateTcpRoute request failed for route {tcp_route_id} in location {location_id} and project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networkservices_v1_networkservices_tcproute_create]