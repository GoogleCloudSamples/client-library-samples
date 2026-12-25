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

# [START networkservices_v1_networkservices_gatewayrouteview_get]
import sys

import google.api_core.exceptions
from google.cloud import network_services_v1

client = network_services_v1.NetworkServicesClient()


def get_gateway_route_view(
    project_id: str, location_id: str, gateway_id: str, route_view_id: str
) -> None:
    """Use the get_gateway_route_view method

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud location where the Gateway exists, such as a region or 'global'.
        gateway_id: The ID of the Gateway resource.
        route_view_id: The identifier of the GatewayRouteView.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}/gateways/"
        f"{gateway_id}/routeViews/{route_view_id}"
    )

    try:
        response = client.get_gateway_route_view(name=name)
        print(f"Retrieved Gateway route view: {response.name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: GetGatewayRouteView request failed for route view {route_view_id} "
            f"on gateway {gateway_id} in location {location_id} of project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networkservices_v1_networkservices_gatewayrouteview_get]