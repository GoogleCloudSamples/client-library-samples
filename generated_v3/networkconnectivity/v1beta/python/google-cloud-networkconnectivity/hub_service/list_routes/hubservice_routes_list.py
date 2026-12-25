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

# [START networkconnectivity_v1beta_hubservice_routes_list]
import sys

import google.api_core.exceptions
from google.cloud import networkconnectivity_v1beta


def list_routes(project_id: str, hub_id: str, route_table_id: str) -> None:
    """Lists routes in a Network Connectivity Center route table.

    Args:
        project_id: Google Cloud project ID.
        hub_id: Identifier of the Network Connectivity Center hub.
        route_table_id: Identifier of the route table.
    """
    client = networkconnectivity_v1beta.HubServiceClient()

    parent = f"projects/{project_id}/locations/global/hubs/{hub_id}/routeTables/{route_table_id}"

    request = networkconnectivity_v1beta.ListRoutesRequest(
        parent=parent,
    )

    try:
        response = client.list_routes(request=request)
        route_count = 0
        for route in response:
            route_count += 1
            print(f"Route: {route.name}")
            print(f"  Destination CIDR: {route.destination_cidr_range}")
            print(f"  Type: {route.type_.name}")
        if route_count == 0:
            print(f"No routes found in route table {route_table_id}.")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the resource exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.GoogleAPICallError as e:
        print(
            f"Error: ListRoutes request failed for route table {route_table_id} in hub {hub_id} for project {project_id}: {e}",
            file=sys.stderr,
        )
# [END networkconnectivity_v1beta_hubservice_routes_list]